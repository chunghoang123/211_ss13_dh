package re.edu.hackathon.common;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class ApiResponse<T> {
    private int statusCode;
    private String message;
    private T data;


}
