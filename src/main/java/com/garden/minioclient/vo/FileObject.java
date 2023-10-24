package com.garden.minioclient.vo;

import lombok.Data;

/**
 * @author Garden
 * @date: 2023/10/24 17:20
 */
@Data
public class FileObject {

    private String bucket;
    private String region;
    private String object;

}
