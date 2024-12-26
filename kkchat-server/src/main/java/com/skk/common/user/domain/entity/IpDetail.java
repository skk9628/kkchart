package com.skk.common.user.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * <p>
 * 用户ip信息
 * </p>
 * @since 2023-03-19
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IpDetail implements Serializable {

    private static final long serialVersionUID = 1L;
    private String ip;
    private String isp;//运营商
    private String isp_id;
    private String city;//城市
    private String city_id;
    private String country;//国家
    private String country_id;
    private String region;//省份
    private String region_id;
}