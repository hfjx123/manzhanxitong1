package com.managementor.common.utils.easyexcel;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.metadata.style.WriteFont;
import com.alibaba.excel.write.style.HorizontalCellStyleStrategy;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

/**
 * EasyExcel工具类
 * 基于阿里巴巴EasyExcel实现的高性能Excel导出工具
 * 支持大数据量导出、自定义样式、多Sheet导出
 *
 * @author managementor
 * @date 2025-01-05
 */
public class EasyExcelUtil {

    private static final Logger log = LoggerFactory.getLogger(EasyExcelUtil.class);

    /**
     * 默认批次大小
     */
    private static final int DEFAULT_BATCH_SIZE = 1000;

    /**
     * 简单导出Excel（单Sheet）
     *
     * @param response  响应对象
     * @param fileName  文件名（不含后缀）
     * @param sheetName Sheet名称
     * @param clazz     数据类型
     * @param data      数据列表
     * @param <T>       泛型
     */
    public static <T> void exportExcel(HttpServletResponse response, String fileName,
                                       String sheetName, Class<T> clazz, List<T> data) {
        try {
            setExcelResponseHeader(response, fileName);
            EasyExcel.write(response.getOutputStream(), clazz)
                    .registerWriteHandler(getDefaultStyleStrategy())
                    .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                    .sheet(sheetName)
                    .doWrite(data);
        } catch (IOException e) {
            log.error("导出Excel失败", e);
            throw new RuntimeException("导出Excel失败: " + e.getMessage());
        }
    }

    /**
     * 大数据量分批导出Excel（推荐）
     * 避免内存溢出
     *
     * @param response  响应对象
     * @param fileName  文件名（不含后缀）
     * @param sheetName Sheet名称
     * @param clazz     数据类型
     * @param data      数据列表
     * @param batchSize 每批数量
     * @param <T>       泛型
     */
    public static <T> void exportExcelBatch(HttpServletResponse response, String fileName,
                                            String sheetName, Class<T> clazz,
                                            List<T> data, int batchSize) {
        if (batchSize <= 0) {
            batchSize = DEFAULT_BATCH_SIZE;
        }
        ExcelWriter excelWriter = null;
        try {
            setExcelResponseHeader(response, fileName);
            excelWriter = EasyExcel.write(response.getOutputStream(), clazz)
                    .registerWriteHandler(getDefaultStyleStrategy())
                    .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                    .build();
            WriteSheet writeSheet = EasyExcel.writerSheet(sheetName).build();

            // 分批写入
            int totalSize = data.size();
            int batchCount = (totalSize + batchSize - 1) / batchSize;
            for (int i = 0; i < batchCount; i++) {
                int fromIndex = i * batchSize;
                int toIndex = Math.min(fromIndex + batchSize, totalSize);
                List<T> batchData = data.subList(fromIndex, toIndex);
                excelWriter.write(batchData, writeSheet);
            }
        } catch (IOException e) {
            log.error("分批导出Excel失败", e);
            throw new RuntimeException("分批导出Excel失败: " + e.getMessage());
        } finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
    }

    /**
     * 多Sheet导出
     *
     * @param response 响应对象
     * @param fileName 文件名（不含后缀）
     * @param configs  Sheet配置列表
     */
    public static void exportExcelMultiSheet(HttpServletResponse response, String fileName,
                                             List<SheetConfig<?>> configs) {
        ExcelWriter excelWriter = null;
        try {
            setExcelResponseHeader(response, fileName);
            excelWriter = EasyExcel.write(response.getOutputStream())
                    .registerWriteHandler(getDefaultStyleStrategy())
                    .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                    .build();

            for (int i = 0; i < configs.size(); i++) {
                SheetConfig<?> config = configs.get(i);
                WriteSheet writeSheet = EasyExcel.writerSheet(i, config.getSheetName())
                        .head(config.getClazz())
                        .build();
                excelWriter.write(config.getData(), writeSheet);
            }
        } catch (IOException e) {
            log.error("多Sheet导出Excel失败", e);
            throw new RuntimeException("多Sheet导出Excel失败: " + e.getMessage());
        } finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
    }

    /**
     * 导出Excel（无样式，纯数据）
     *
     * @param response  响应对象
     * @param fileName  文件名（不含后缀）
     * @param sheetName Sheet名称
     * @param clazz     数据类型
     * @param data      数据列表
     * @param <T>       泛型
     */
    public static <T> void exportExcelSimple(HttpServletResponse response, String fileName,
                                             String sheetName, Class<T> clazz, List<T> data) {
        try {
            setExcelResponseHeader(response, fileName);
            EasyExcel.write(response.getOutputStream(), clazz)
                    .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                    .sheet(sheetName)
                    .doWrite(data);
        } catch (IOException e) {
            log.error("导出Excel失败", e);
            throw new RuntimeException("导出Excel失败: " + e.getMessage());
        }
    }

    /**
     * 读取Excel文件
     *
     * @param inputStream 输入流
     * @param clazz       数据类型
     * @param <T>         泛型
     * @return 数据列表
     */
    public static <T> List<T> readExcel(InputStream inputStream, Class<T> clazz) {
        return EasyExcel.read(inputStream).head(clazz).sheet().doReadSync();
    }

    /**
     * 读取Excel文件（指定Sheet）
     *
     * @param inputStream 输入流
     * @param clazz       数据类型
     * @param sheetNo     Sheet序号（从0开始）
     * @param <T>         泛型
     * @return 数据列表
     */
    public static <T> List<T> readExcel(InputStream inputStream, Class<T> clazz, int sheetNo) {
        return EasyExcel.read(inputStream).head(clazz).sheet(sheetNo).doReadSync();
    }

    /**
     * 设置Excel响应头
     *
     * @param response 响应对象
     * @param fileName 文件名
     * @throws IOException IO异常
     */
    private static void setExcelResponseHeader(HttpServletResponse response, String fileName) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String encodedFileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + encodedFileName + ".xlsx");
    }

    /**
     * 获取默认样式策略
     *
     * @return 样式策略
     */
    private static HorizontalCellStyleStrategy getDefaultStyleStrategy() {
        // 表头样式
        WriteCellStyle headWriteCellStyle = new WriteCellStyle();
        headWriteCellStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        headWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);
        headWriteCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        headWriteCellStyle.setBorderTop(BorderStyle.THIN);
        headWriteCellStyle.setBorderBottom(BorderStyle.THIN);
        headWriteCellStyle.setBorderLeft(BorderStyle.THIN);
        headWriteCellStyle.setBorderRight(BorderStyle.THIN);
        WriteFont headWriteFont = new WriteFont();
        headWriteFont.setFontHeightInPoints((short) 12);
        headWriteFont.setBold(true);
        headWriteCellStyle.setWriteFont(headWriteFont);

        // 内容样式
        WriteCellStyle contentWriteCellStyle = new WriteCellStyle();
        contentWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);
        contentWriteCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        contentWriteCellStyle.setBorderTop(BorderStyle.THIN);
        contentWriteCellStyle.setBorderBottom(BorderStyle.THIN);
        contentWriteCellStyle.setBorderLeft(BorderStyle.THIN);
        contentWriteCellStyle.setBorderRight(BorderStyle.THIN);
        WriteFont contentWriteFont = new WriteFont();
        contentWriteFont.setFontHeightInPoints((short) 11);
        contentWriteCellStyle.setWriteFont(contentWriteFont);

        return new HorizontalCellStyleStrategy(headWriteCellStyle, contentWriteCellStyle);
    }

    /**
     * Sheet配置类
     *
     * @param <T> 数据类型
     */
    public static class SheetConfig<T> {
        private String sheetName;
        private Class<T> clazz;
        private List<T> data;

        public SheetConfig() {
        }

        public SheetConfig(String sheetName, Class<T> clazz, List<T> data) {
            this.sheetName = sheetName;
            this.clazz = clazz;
            this.data = data;
        }

        public String getSheetName() {
            return sheetName;
        }

        public void setSheetName(String sheetName) {
            this.sheetName = sheetName;
        }

        public Class<T> getClazz() {
            return clazz;
        }

        public void setClazz(Class<T> clazz) {
            this.clazz = clazz;
        }

        public List<T> getData() {
            return data;
        }

        public void setData(List<T> data) {
            this.data = data;
        }
    }
}
