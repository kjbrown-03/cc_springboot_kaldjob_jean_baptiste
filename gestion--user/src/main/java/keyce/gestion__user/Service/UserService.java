package keyce.gestion__user.Service;

import keyce.gestion__user.Entity.User;

import java.util.List;

public interface UserService {
    public List<User> getentity();
    public User create(User user);
    public User update(User user);
    public void delete(Long id);


}
