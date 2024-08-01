package com.ruoyi.system.api.Dto;


import lombok.Data;

@Data
public class SysFileInfo {
    /**
     * 文件编号
     */
    private Long fileId;

    /**
     * 文件名称
     */
    private String fileName;

    /**
     * 文件路径
     */
    private String filePath;
}
