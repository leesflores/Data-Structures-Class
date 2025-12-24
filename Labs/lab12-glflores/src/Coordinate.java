public class Coordinate {
    public final int x;
    public final int y;

    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Let two Coordinates be equals if they represent the same (x,y) coordinate
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (getClass() != o.getClass()) return false;

        Coordinate that = (Coordinate) o;

        return (this.x==that.x && this.y==that.y);
    }

    @Override
    public int hashCode() {
        // this hashCode is invalid, what is wrong with it?
        // Answer: Objects are being mapped to a random index/bucket
        // even if they have the same x and y values.

        // pick a random integer from 0 to largest positive integer
        // return (int)(Math.random()*Integer.MAX_VALUE);

        // return x + y;
        // This return statement ensures the collisions are as bad as possible.
        // There are many x and y pairs that, when added, equal each other.
        // For example, if x + y = 10, x and y could be (1,9),(2,8),(3,7)...etc.
        // Therefore, there will be a lot of Coordinate objects that end up in the same index/bucket.

        // However, when coefficients are put in front of x and y, Coordinate objects
        // are less likely to end up in the same bucket.
        // First of all, different coefficients in front of x and y ensure that the values
        // of x and y are not interchangeable.
        // return (2*x) + (3*y);
        // Before, a coordinate pair of (1,3) would give the same result as (3,1), but now it won't.
        // However, there are still many coordinate pairs that will end up in the same bucket.
        // (10,2),(7,4),(4,6)...etc will all give the same result.

        // Increasing the weight of the coefficients decreases the number of collisions.
        // There are fewer ways to fit higher coefficients into an end result.
        // Some combination of 2 and 3 is much easier to fit into an integer than some combination
        // of 101 and 99.
        // return (101*x) + (99*y);

        // Decreasing the difference between the coefficients decreases the number of collisions.
        // 99 is more likely to fit into 101 than 100.
        return (100*x) + (99*y);
        // This is a very optimal solution.
    }

    public static void main(String[] args) {
        /*
        This program checks two correctness requirements
        - Coordinate.equals is meaningful
        - c1.equals(c2) implies c1.hashCode() == c2.hashCode()

        And it checks one performance requirement: collision rate of hashCode.
        We simulate inserting 10k different Coordinates into a hash table of size 100k
        and a hash table of size 7500. A lower collision rate indicates that
        a HashMap<Coordinate,?> or HashSet<Coordinate> would having better search times.
        Try to get the lowest rate you can!
         */
        CollisionDetector detectorEasy = new CollisionDetector(100000);
        CollisionDetector detectorHard = new CollisionDetector(7500);

        for (int i=0; i<100; i++) {
            for (int j=0; j<100; j++) {
                Coordinate c1 = new Coordinate(i, j);
                Coordinate c2 = new Coordinate(i, j);

                if (!c1.equals(c2)) {
                    throw new RuntimeException("Need to implement equals");
                } else if (c1.hashCode() != c2.hashCode()) {
                    throw new RuntimeException("Invalid hashcode. Violates the condition that c1.equals(c2) implies c1.hashCode()==c2.hashCode()");
                } else {
                    // equals and hashCode are valid

                    // check for collisions with hashCodes of other Coordinates
                    detectorEasy.checkHashCode(c1.hashCode());
                    detectorHard.checkHashCode(c1.hashCode());
                }
            }
        }
        System.out.println("Equals and hashCode are valid, so they will work with HashMap/HashSet");
        System.out.println("Collision rate (hash table capacity 100000): " + detectorEasy.getCollisionStats());
        System.out.println("Collision rate (hash table capacity 10000): " + detectorHard.getCollisionStats());
    }
}
