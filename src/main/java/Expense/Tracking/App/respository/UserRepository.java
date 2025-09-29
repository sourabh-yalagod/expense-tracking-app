package Expense.Tracking.App.respository;

import Expense.Tracking.App.entity.UserInfo;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<UserInfo, String> {
    public UserInfo findByUserId(String id);
    public UserInfo findByUsername(String username);
}
