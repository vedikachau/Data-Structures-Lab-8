//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    // add six to a number
    public static int addSix(int a) {
        return a + 6;
    }

    static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        IO.println(String.format("Hello and welcome!"));

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            IO.println("i = " + Main.addSix(i));
        }

        //first was outputting weird so have to do warm up round first.
        for (int round = 0; round < 5; round++) {
            bSTree<Spot> small = insertn(1000);
            bSTree<Spot> medium = insertn(100000);
            LLtimeMs(small, 5000);
            LLtimeMs(medium, 5000);
        }

        int[] sizes = {1000, 100000, 10000000};
        for(int n: sizes){
            bSTree<Spot> tree = insertn(n);
            IO.println("Size: " + n + ", Time: " + LLtimeMs(tree, 1000));
        }


    }

    record Spot(String name, double latitude, double longitude) implements Comparable<Spot> {
        public int compareTo(Spot spot1) {
            //just for longitude
            if (spot1.longitude < this.longitude) {
                return -1;
            } else if (spot1.longitude == this.longitude) {
                return 0;
            } else {
                return 1;
            }
        }

        public static Spot randomSpot() {
            String s = "";
            for (int i = 0; i < 4; i++) {
                char c = (char) ((Math.random() * 26) + 97);
                s += c;
            }

            //latitude is -90 to 90 and longitude is -180 to 180
            double randomNumLat = Math.random() * 2 - 1;
            double latradians = Math.asin(randomNumLat);
            double lat = Math.toDegrees(latradians);

            double longit = (Math.random() * 360) - 180;

            return new Spot(s, lat, longit);
        }
    };


    //generic binary search tree for insert, delete, search
    record bSTree<T>(T val, bSTree<T> left, bSTree<T> right) { };

    static <T extends Comparable<T>> bSTree<T> insert(bSTree<T> t, T val) {
        switch (t) {
            case null:
                return new bSTree(val, null, null);
            case bSTree<T>(T v, bSTree<T> l, bSTree<T> r):
                if (v.compareTo(val) < 0) {
                    return new bSTree<T>(v, insert(l, val), r);
                } else {
                    return new bSTree<T>(v, l, insert(r, val));
                }
        }
    }

    static <T extends Comparable<T>> T search(bSTree<T> t, T val) {
        switch (t) {
            case null:
                return null;
            case bSTree<T>(T v, bSTree<T> l, bSTree<T> r):
                if (v.compareTo(val) == 0) {
                    return v;
                } else if (v.compareTo(val) < 0) {
                    return search(l, val);
                } else {
                    return search(r, val);
                }
        }
    }

    static <T extends Comparable<T>> T findGreatest(bSTree<T> t) {
        switch (t) {
            case null:
                return null;
            case bSTree<T>(T v, bSTree<T> l, bSTree<T> r):
                //once it hits the left side leaf
                if (r == null) {
                    return v;
                }
                return findGreatest(r);
        }
    }

    static <T extends Comparable<T>> bSTree<T> delete(bSTree<T> t, T val) {
        //replace root with the value of the greatest of left subtree, replace greatest of left subtree with its left child
        switch (t) {
            case null:
                return null;
            case bSTree<T>(T v, bSTree<T> l, bSTree<T> r):
                if (v.compareTo(val) == 0) {
                    //this is the one you wanna delete
                    //so think about the 3 cases, if no child, then just get rid of it
                    if (l == null && r == null) {
                        return null;
                    }
                    //if one child, replace the val with the child and make child null
                    else if (l == null && r != null || r == null && l != null) {
                        if (r != null) {
                            return r;
                        } else {
                            return l;
                        }
                    }
                    //if two children then find greatest of left subtree. that becomes val, then the greatest becomes null
                    else {
                        //find greatest of left subtree. that becomes val, then the greatest becomes null
                        //then have to delete greatest from the left
                        T greatest = findGreatest(l);
                        return new bSTree<T>(greatest, delete(l, greatest), r);
                    }
                } else if (v.compareTo(val) < 0) {
                    return new bSTree<T>(v, delete(l, val), r);
                } else {
                    return new bSTree<T>(v, l, delete(r, val));
                }
        }
    }


    //Create a binary search tree containing a thousand, a hundred thousand,
    // ten million, and fifty million elements. How long does it take to insert a random element into each of these trees?
    // Draw a graph of your result.

    static bSTree<Spot> insertn(int n){
        bSTree<Spot> tree1 = null;
        for(int i=0;i<n;i++){
            tree1 = insert(tree1, Spot.randomSpot());
        }
        return tree1;
    }

    //take the avergae over multiple trials
    static long LLtimeMs(bSTree<Spot> tree, int trials) {
        long total = 0;
        for(int i=0;i<trials;i++) {
            long start = System.nanoTime();
            tree = insert(tree, Spot.randomSpot());
            long end = System.nanoTime();
            total += (end - start);
        }
        return total / trials;
    }

    //Develop the "greatestLowerBound" function, that accepts a binary search tree and a longitude,
    // and returns the spot in the tree that is closest to the given longitude without going over.

   static Spot greatestLowerBound(bSTree<Spot> t, double l){
       Spot check = new Spot("", 90, l);
       Spot bestSpot;
       switch (t) {
           case null:
               return null;
           case bSTree<Spot>(Spot v, bSTree<Spot> le, bSTree<Spot> r):
               if (v.compareTo(check) == 0) {
                   return v;
               } else if (v.compareTo(check) < 0) {
                   bestSpot = greatestLowerBound(le, l);
               } else {
                   bestSpot = greatestLowerBound(r, l);
                   if(bestSpot==null){
                       return v;
                   }
                   else{
                       return bestSpot;
                   }
               }
       }
       return bestSpot;
    }


}
