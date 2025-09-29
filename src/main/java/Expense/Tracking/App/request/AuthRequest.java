package Expense.Tracking.App.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class AuthRequest {

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public class AuthRequestDTO {

        private String username;
        private String password;
    }
}
