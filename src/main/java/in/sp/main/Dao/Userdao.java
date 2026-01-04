package in.sp.main.Dao;

import java.util.List;
import in.sp.main.entities.User;

public interface Userdao {

    // Single record operations
    void save(User user);
    User getById(Long id);
    void update(User user);
    void delete(User user);

    // Batch operation
    void saveUsersInBatch(List<User> users);   // 👈 new method for batch insert
    
    void updateUsersInBatch(List<User> users);  // Batch update
    List<Long> findMissingId();
    void updateSequence();
    List<User> getAllUsers();

    
}
