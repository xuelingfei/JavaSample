package com.example.javasample.domain;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.util.List;

/**
 * 博客
 *
 * @author Kylin
 */
@Schema(name = "博客", description = "博客对象")
@TableName("blog")
@Data
@EqualsAndHashCode(callSuper = true)
public class BlogDO extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "博客ID")
    private Long id;

    @Schema(description = "博客标题")
    private String title;

    @Schema(description = "作者ID")
    private Long authorId;

    @Schema(description = "作者")
    private UserDO author;

    @Schema(description = "共同作者ID")
    private Long coAuthorId;

    @Schema(description = "共同作者")
    @TableField(exist = false)
    private UserDO coAuthor;

    @Schema(description = "博文")
    private List<PostDO> posts;

}
