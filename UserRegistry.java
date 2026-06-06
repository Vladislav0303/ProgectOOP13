import java.io.*;
import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.Scanner;

public class UserRegistry {
    LinkedList<User> linkedList = new LinkedList<>();
    public byte id = 1;
    boolean success;

    public void registerUser(String login, String password) {
        for (User user : linkedList) {
            if (user.name != null && user.name.name != null && user.name.name.equals(login)) {
                System.out.println("Користувач " + login + " вже є у списку");
                return;
            }
        }
        User user = new User();
        UserIdentifier userIdentifier = new UserIdentifier();
        userIdentifier.name = login;
        userIdentifier.setNum(id);
        user.name = userIdentifier;
        user.setPassword(password);
        user.setLastLoginDate(LocalDateTime.now());
        user.setLoggedIn(false);
        linkedList.add(user);
        id++;
        System.out.println("Ви успішно зареєстровалися");
        System.out.println(LocalDateTime.now());
    }
    public void loginUser(String login, String password) {
        for (User user : linkedList) {
            if (user.name != null && login.equals(user.name.name)) {
                if (password.equals(user.getPassword())) {
                    System.out.println("Ви успішно увійшли в систему");
                    user.setLoggedIn(true);
                    System.out.println("Користувач онлайн");
                    return;
                } else {
                    System.out.println("Невірний пароль");
                    return;
                }
            }
        }
        System.out.println("Неможливо ідентифікувати або аутентифікувати користувача");
    }
    public void logoutUser(byte userId) {
        for (User user : linkedList) {
            if (user.getId() != null && user.getId().getNum() == userId) {
                user.setLoggedIn(false);
                System.out.println("Ви вийшли з системи");
                return;
            }
        }
        System.out.println("Користувача не знайдено");
    }
    public void isUserRegistered(String login) {
        for (User user : linkedList) {
            if (user.name != null && login.equals(user.name.name)) {
                System.out.println("Користувач " + login + " зареєстрований");
                return;
            }
        }
        System.out.println("Такий користувач не зареєстрований");
    }
    public void removeUser(byte Id) {
        for (User user : linkedList) {
            if (user.getId() != null && user.getId().getNum() == Id) {
                linkedList.remove(user);
                System.out.println("Користувача успішно видалено");
                return;
            }
        }
        System.out.println("Користувача не знайдено");
    }
    public void displayAllUsers() {
        for (User user : linkedList) {
            System.out.print("|" + user.name + " " + user.isLoggedIn() + "| ");
        }
        System.out.println();
    }
    public LinkedList<UserIdentifier> getUserList() {
        LinkedList<UserIdentifier> linkedList = new LinkedList<>();
        UserIdentifier identifier_user = new UserIdentifier();
        Scanner sc = new Scanner(System.in);
        System.out.println("Введіть порядок");
        identifier_user.name = sc.nextLine();
        linkedList.add(identifier_user);
        for (var l : linkedList) {
            System.out.print("|" + l.name + "| ");
        }
        System.out.println();
        return linkedList;
    }
    public void getInOrder() {
        for (var i : linkedList) {
            System.out.println(i);
        }
        User us = new User();
        UserSort sort = (user, user1) -> {
            us.compare(user.name, user1.name);
            return success = true;
        };
        System.out.println(sort.sort(linkedList.element(),us));
    }
    public void getFiltered() {
        FilterUser filterUser = user -> {
            LocalDateTime dateTime = LocalDateTime.of(2025, 1, 1, 1, 0, 0);
            for (var i : linkedList) {
                if (user.getLastLoginDate().isBefore(dateTime)) {
                    System.out.println(i.name + " " + user.getLastLoginDate());
                    success = true;
                }
                else {
                    success = false;
                }
            }
            return success;
        };
        System.out.println(filterUser.filter(linkedList.element()));
    }
    public void write_file() {
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream("Data.file")))
        {
            outputStream.writeObject(linkedList);

        } catch (IOException e) {
        }
    }
    public void read_file() {
        try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream("Data.file"))){
            System.out.print(objectInputStream.readObject() + "\n");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}