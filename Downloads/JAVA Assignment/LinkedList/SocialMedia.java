
import java.util.*;

class SocialMedia {

    class User {
        int id, age;
        String name;
        ArrayList<Integer> friends = new ArrayList<>();
        User next;

        User(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }
    }

    User head;

    void addUser(int id, String name, int age) {
        User node = new User(id, name, age);

        if (head == null) {
            head = node;
            return;
        }

        User temp = head;
        while (temp.next != null)
            temp = temp.next;

        temp.next = node;
    }

    User findUser(int id) {
        User temp = head;

        while (temp != null) {
            if (temp.id == id)
                return temp;

            temp = temp.next;
        }

        return null;
    }

    void searchName(String name) {
        User temp = head;

        while (temp != null) {
            if (temp.name.equalsIgnoreCase(name))
                System.out.println(temp.id + " " + temp.name);

            temp = temp.next;
        }
    }

    void searchID(int id) {
        User user = findUser(id);

        if (user != null)
            System.out.println(user.name);
        else
            System.out.println("User not found");
    }

    // Add friendship in both directions
    void addFriend(int id1, int id2) {
        User u1 = findUser(id1);
        User u2 = findUser(id2);

        if (u1 == null || u2 == null || id1 == id2) return;

        if (!u1.friends.contains(id2))
            u1.friends.add(id2);

        if (!u2.friends.contains(id1))
            u2.friends.add(id1);
    }

    // Remove friendship
    void removeFriend(int id1, int id2) {
        User u1 = findUser(id1);
        User u2 = findUser(id2);

        if (u1 != null)
            u1.friends.remove(Integer.valueOf(id2));

        if (u2 != null)
            u2.friends.remove(Integer.valueOf(id1));
    }

    // Find mutual friends
    void mutualFriends(int id1, int id2) {
        User u1 = findUser(id1);
        User u2 = findUser(id2);

        if (u1 == null || u2 == null) return;

        for (int id : u1.friends) {
            if (u2.friends.contains(id)) {
                User mutual = findUser(id);

                if (mutual != null)
                    System.out.println(mutual.name);
            }
        }
    }

    // Display all friends
    void displayFriends(int id) {
        User user = findUser(id);

        if (user == null) return;

        for (int friendID : user.friends) {
            User friend = findUser(friendID);

            if (friend != null)
                System.out.println(friend.name);
        }
    }

    // Count friends of every user
    void countFriends() {
        User temp = head;

        while (temp != null) {
            System.out.println(temp.name + " = " +
                    temp.friends.size() + " friends");

            temp = temp.next;
        }
    }

    public static void main(String[] args) {

        SocialMedia sm = new SocialMedia();

        sm.addUser(1, "Gaurvi", 20);
        sm.addUser(2, "Riya", 21);
        sm.addUser(3, "Priya", 20);
        sm.addUser(4, "Aman", 22);

        sm.addFriend(1, 2);
        sm.addFriend(1, 3);
        sm.addFriend(2, 3);
        sm.addFriend(2, 4);

        System.out.println("Friends of Gaurvi:");
        sm.displayFriends(1);

        System.out.println("Mutual Friends:");
        sm.mutualFriends(1, 2);

        sm.countFriends();

        sm.removeFriend(1, 2);
    }
}
