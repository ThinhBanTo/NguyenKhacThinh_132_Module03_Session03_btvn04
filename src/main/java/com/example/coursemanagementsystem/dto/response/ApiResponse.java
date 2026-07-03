package com.example.coursemanagementsystem.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class ApiResponse <T> {
    private boolean success;
    private String message;
    private T data;

    /*
    tư duy:
        -giống cấu trúc: Object FindbyId (....) --> Trả về Object
        -Nhưng với kiểu generic, thì khi khởi tạo đối tượng (Instance Level) --> <T> mới đc định nghĩa = Object
        -Vậy ta cần sử dụng ApiRespone<T> nhu 1 object
     */
}
