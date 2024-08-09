package cn.postgraduate.postgraduateapi.note.pojo.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class GetEarlyNoteFileListParam {

    @ApiModelProperty(value = "用户id")
    @NotEmpty(message = "用户id不能为空")
    private long userId;

    @ApiModelProperty(value = "需要的数据类型: 1:image,默认全部 ")
    private Integer fileFilter;

    @ApiModelProperty(value = "页码")
    private Integer pageNum;
}
