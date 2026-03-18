package com.entity;

import lombok.Data;
import java.util.Date;

@Data
public class UserDownload {
    private Integer id;
    private Integer userId;
    private Integer materialId;
    private Date downloadTime;
}
