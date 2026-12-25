package com.example.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * User: 服装企业云盘
 * Date: 2019/4/14 21:00
 * Desc: 链接vo
 */
@Data
public class LinkVo implements Serializable {
    private String userName;

    private String userId;

    private String email;

    private String dept;

    private String imgPath;

    private String fileId;

    private String fileName;
}
