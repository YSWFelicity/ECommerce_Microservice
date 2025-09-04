package com.atguigu.spzx.model.vo.product;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
@Schema(name = "分类品牌VO")
public class CategoryBrandVO {
    private Long id;
    @Schema(name = "品牌名称")
    private String brandName;
    @Schema(name = "品牌图标")
    private String brandLogo;
    @Schema(name = "分类名称")
    private String categoryName;
    @Schema(name = "创建时间")
    private Date createTime;
}