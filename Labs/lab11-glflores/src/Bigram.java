// Bigram: a certain pair of words appears adjacent to each other
//
// Map where key is Bigram and value is number of time Bigram appears.
// This is what BigramCounter does.
// observePair() increments the count for the two words
// getCount() returns number of times Bigram occurs
//
// Complete Bigram class so that it functions properly as a key in a map.
// When Map uses get() method, it uses equals() to see if the input is equal to the key.
// Need to implement equals() method in the Bigram class.

// Steps:
// Implement equals method().
// Reference: prelab#11 Cat.java.
// Basically just copy Cat.java.

// Questions:
// What is that last line of the Cat equals() method though?
// What is Objects.equals(...)?



class Bigram {
    public final String word1;
    public final String word2;

    public Bigram(String word1, String word2) {
        this.word1 = word1;
        this.word2 = word2;
    }


    // standard equals() method to account for memory allocation
    public boolean equals(Object o) {
        if (this == o) return true; // if object is being compared to itself
        if (this == null || getClass() != o.getClass()) return false; // if object points to nothing, or the classes
                                                                      // don't match up

        Bigram bigram = (Bigram) o; // casting down to Bigram

        return (this.word1==bigram.word1 && this.word2==bigram.word2); // comparing individual parts of the objects
    }
}
