package Expense.Tracking.App.models;

import Expense.Tracking.App.entity.UserInfo;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

@JsonNaming(PropertyNamingStrategy.SnakeCaseStrategy.class)
public class UserInfoDto extends UserInfo {
    private String email;
    private String firstName;
    private String lastName;
    private String phoneNumber;
}