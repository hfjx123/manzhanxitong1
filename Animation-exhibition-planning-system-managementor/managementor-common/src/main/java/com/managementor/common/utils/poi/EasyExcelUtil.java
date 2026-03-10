package com.managementor.common.utils.poi;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.metadata.style.WriteFont;
import com.alibaba.excel.write.style.HorizontalCellStyleStrategy;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.VerticalAlignment;

/**
 * EasyExcel工具类
 * 基于EasyExcel实现高性能、低内存的Excel导出功能
 * 支持大数据量导出、自定义样式、多Sheet导出等高级特性
 * 
 * @author managementor
 * @date 2025-01-XX
 */
public class EasyExcelUtil
{
    private static final Logger log = LoggerFactory.getLogger(EasyExcelUtil.class);

    /**
     * 导出Excel到HttpServletResponse
     * 
     * @param response HttpServletResponse
     * @param fileName 文件名（不含扩展名）
     * @param sheetName Sheet名称
     * @param head 表头类
     * @param data 数据列表
     * @param <T> 数据类型
     */
    public static <T> void exportExcel(HttpServletResponse response, String fileName, 
            String sheetName, Class<T> head, List<T> data)
    {
        try
        {
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String encodedFileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
            response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + encodedFileName + ".xlsx");
            
            EasyExcel.write(response.getOutputStream(), head)
                    .sheet(sheetName)
                    .registerWriteHandler(new HorizontalCellStyleStrategy(createHeadStyle(), createContentStyle()))
                    .doWrite(data);
        }
        catch (IOException e)
        {
            log.error("导出Excel失败", e);
            throw new RuntimeException("导出Excel失败", e);
        }
    }

    /**
     * 导出Excel到OutputStream
     * 
     * @param outputStream 输出流
     * @param fileName 文件名（不含扩展名）
     * @param sheetName Sheet名称
     * @param head 表头类
     * @param data 数据列表
     * @param <T> 数据类型
     */
    public static <T> void exportExcel(OutputStream outputStream, String fileName, 
            String sheetName, Class<T> head, List<T> data)
    {
        EasyExcel.write(outputStream, head)
                .sheet(sheetName)
                .registerWriteHandler(new HorizontalCellStyleStrategy(createHeadStyle(), createContentStyle()))
                .doWrite(data);
    }

    /**
     * 大数据量分批次导出Excel（分批写入，避免内存溢出）
     * 
     * @param response HttpServletResponse
     * @param fileName 文件名
     * @param sheetName Sheet名称
     * @param head 表头类
     * @param dataList 数据列表
     * @param batchSize 每批数据量
     * @param <T> 数据类型
     */
    public static <T> void exportExcelBatch(HttpServletResponse response, String fileName, 
            String sheetName, Class<T> head, List<T> dataList, int batchSize)
    {
        try
        {
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String encodedFileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
            response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + encodedFileName + ".xlsx");
            
            ExcelWriter excelWriter = EasyExcel.write(response.getOutputStream(), head).build();
            WriteSheet writeSheet = EasyExcel.writerSheet(sheetName)
                    .registerWriteHandler(new HorizontalCellStyleStrategy(createHeadStyle(), createContentStyle()))
                    .build();
            
            // 分批写入数据
            int total = dataList.size();
            for (int i = 0; i < total; i += batchSize)
            {
                int end = Math.min(i + batchSize, total);
                List<T> batch = dataList.subList(i, end);
                excelWriter.write(batch, writeSheet);
                log.debug("已写入数据: {}/{}", end, total);
            }
            
            excelWriter.finish();
        }
        catch (IOException e)
        {
            log.error("分批导出Excel失败", e);
            throw new RuntimeException("分批导出Excel失败", e);
        }
    }

    /**
     * 多Sheet导出Excel
     * 
     * @param response HttpServletResponse
     * @param fileName 文件名
     * @param sheetConfigs Sheet配置列表（每个配置包含sheetName、head、data）
     * @param <T> 数据类型
     */
    public static <T> void exportExcelMultiSheet(HttpServletResponse response, String fileName, 
            List<SheetConfig<T>> sheetConfigs)
    {
        try
        {
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String encodedFileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
            response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + encodedFileName + ".xlsx");
            
            ExcelWriter excelWriter = EasyExcel.write(response.getOutputStream()).build();
            
            int sheetNo = 0;
            for (SheetConfig<T> config : sheetConfigs)
            {
                WriteSheet writeSheet = EasyExcel.writerSheet(sheetNo++, config.getSheetName())
                        .head(config.getHead())
                        .registerWriteHandler(new HorizontalCellStyleStrategy(createHeadStyle(), createContentStyle()))
                        .build();
                excelWriter.write(config.getData(), writeSheet);
            }
            
            excelWriter.finish();
        }
        catch (IOException e)
        {
            log.error("多Sheet导出Excel失败", e);
            throw new RuntimeException("多Sheet导出Excel失败", e);
        }
    }

    /**
     * 从InputStream读取Excel
     * 
     * @param inputStream 输入流
     * @param head 表头类
     * @param readListener 读取监听器（用于处理每行数据）
     * @param <T> 数据类型
     */
    public static <T> void readExcel(InputStream inputStream, Class<T> head, 
            com.alibaba.excel.read.listener.ReadListener<T> readListener)
    {
        EasyExcel.read(inputStream, head, readListener).sheet().doRead();
    }

    /**
     * 创建表头样式
     */
    private static WriteCellStyle createHeadStyle()
    {
        WriteCellStyle headStyle = new WriteCellStyle();
        // 设置背景颜色
        headStyle.setFillForegroundColor(IndexedColors.GREY_50_PERCENT.getIndex());
        // 设置字体
        WriteFont headFont = new WriteFont();
        headFont.setFontHeightInPoints((short) 12);
        headFont.setBold(true);
        headFont.setColor(IndexedColors.WHITE.getIndex());
        headStyle.setWriteFont(headFont);
        // 设置对齐方式
        headStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);
        headStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        return headStyle;
    }

    /**
     * 创建内容样式
     */
    private static WriteCellStyle createContentStyle()
    {
        WriteCellStyle contentStyle = new WriteCellStyle();
        // 设置对齐方式
        contentStyle.setHorizontalAlignment(HorizontalAlignment.LEFT);
        contentStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        return contentStyle;
    }

    /**
     * Sheet配置类
     */
    public static class SheetConfig<T>
    {
        private String sheetName;
        private Class<T> head;
        private List<T> data;

        public SheetConfig(String sheetName, Class<T> head, List<T> data)
        {
            this.sheetName = sheetName;
            this.head = head;
            this.data = data;
        }

        public String getSheetName()
        {
            return sheetName;
        }

        public Class<T> getHead()
        {
            return head;
        }

        public List<T> getData()
        {
            return data;
        }
    }
}

