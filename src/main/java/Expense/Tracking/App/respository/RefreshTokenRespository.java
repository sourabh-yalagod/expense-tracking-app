package Expense.Tracking.App.respository;

import Expense.Tracking.App.entity.RefreshToken;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RefreshTokenRespository extends CrudRepository<RefreshToken,String> {
    public String findByToken(String id);
}
