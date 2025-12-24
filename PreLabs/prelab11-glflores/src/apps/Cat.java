package apps;

import java.util.Objects;

public class Cat {
    private final int age;
    private final String breed;

    public Cat(int age, String breed) {
        this.age = age;
        this.breed = breed;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false; // I think I should ignore this
        Cat cat = (Cat) o;
        return age == cat.age &&
                Objects.equals(breed, cat.breed); // to compare two strings, you cannot use ==, you have to use equals()
    }


    // You may ignore this method for now
    // It is only here to make the HashSet work in BasicSetApplication
    @Override
    public int hashCode() {
        return Objects.hash(age, breed);
    }

}
