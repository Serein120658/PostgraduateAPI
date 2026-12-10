package cn.postgraduate.postgraduateapi.note.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class GetEarlyNoteFileListParam {

    @Schema(description = "用户id")
    @NotNull(message = "用户id不能为空")
    private Long userId;

    @Schema(description = "需要的数据类型: 1:image,默认全部 ")
    private Integer fileFilter;

    @Schema(description = "页码")
    private Integer pageNum;
}
