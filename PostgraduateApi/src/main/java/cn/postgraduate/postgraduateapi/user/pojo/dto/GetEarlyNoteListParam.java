package cn.postgraduate.postgraduateapi.user.pojo.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class GetEarlyNoteListParam {

    @ApiModelProperty(value = "用户id")
    @NotEmpty(message = "用户id不能为空")
    private long userId;

    @ApiModelProperty(value = "需要的数据类型: 1:image,默认全部 ")
    private Integer imageFilter;

    @ApiModelProperty(value = "页码")
    private Integer pageNum;
}
