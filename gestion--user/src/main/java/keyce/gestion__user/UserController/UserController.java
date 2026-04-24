package keyce.gestion__user.UserController;

import keyce.gestion__user.Entity.User;
import keyce.gestion__user.Service.UserService;
import keyce.gestion__user.UserRepository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController{
 private final UserRepository userRepository;

 public UserController(UserRepository userRepository) {
  this.userRepository = userRepository;
 }
 @GetMapping("/allusers")
 public List<User> getentity(){
  return userRepository.findAll();
 }
 @GetMapping("/{id}")
 public User getPersonneById(@PathVariable Long id) {
  return userRepository.findById(id).orElse(null);
 }
 @PostMapping("/createUser")
 public User create(@RequestBody User user){
  return userRepository.save(user);
 }
 @PatchMapping("/{id}")
 public User update(@RequestBody User user, @PathVariable Long id){
 user.setId(id);
  return userRepository.save(user);
 }
 @DeleteMapping("/{id}")
 public void delete(@PathVariable Long id){
  userRepository.deleteById(id);
 }
 }