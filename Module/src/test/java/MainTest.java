import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void addSix() {
        assertEquals(45, Main.addSix(39));
    }

    @Test
    void compareTo(){
        Main.Spot spot1 = new Main.Spot("", 90, 145);
        assertEquals(0, spot1.compareTo(new Main.Spot("", 30, 145)));
    }

    @Test
    void insert() {
        Main.bSTree<Integer> tree1 = new Main.bSTree<Integer>(null, null, null);
        Main.insert(tree1, 4);
        assertEquals(new Main.bSTree<Integer>(4, null, null), tree1 );
    }

    @Test
    void insert2() {
        Main.bSTree<Integer> tree1 = new Main.bSTree<Integer>(4,
                new Main.bSTree<Integer>(3, null, null), null);
        Main.insert(tree1, 2);
        assertEquals(new Main.bSTree<Integer>(4, new Main.bSTree<Integer>(3,
                new Main.bSTree<Integer>(2, null, null), null), null), tree1);
    }

    @Test
    void search() {
        Main.bSTree<Integer> tree1 = new Main.bSTree<Integer>(4, null, null);
        assertEquals(4, Main.search(tree1, 4));
    }

    @Test
    void search2() {
        Main.bSTree<Integer> tree1 = new Main.bSTree<Integer>(4, null, null);
        assertEquals(null, Main.search(tree1, 6));
    }

    //case with no children
    @Test
    void delete() {
        Main.bSTree<Integer> tree1 = new Main.bSTree<Integer>(4,
                new Main.bSTree<Integer>(3, null, null), null);
        Main.delete(tree1, 3);
        assertEquals(new Main.bSTree<Integer>(4, null, null), tree1);
    }

    //case with one child
    @Test
    void delete2() {
        Main.bSTree<Integer> tree1 = new Main.bSTree<Integer>(4, new Main.bSTree<Integer>(3,
                new Main.bSTree<Integer>(2, null, null), null), null);
        Main.delete(tree1, 3);
        assertEquals(new Main.bSTree<Integer>(4,
                new Main.bSTree<Integer>(2, null, null), null), tree1);
    }

    //case with two children
    @Test
    void delete3() {
        Main.bSTree<Integer> tree1 = new Main.bSTree<Integer>(5, new Main.bSTree<Integer>(3,
                new Main.bSTree<Integer>(2, null, null), new Main.bSTree<Integer>(4, null, null)), null);
        Main.delete(tree1, 3);
        assertEquals(new Main.bSTree<Integer>(5,
                new Main.bSTree<Integer>(2, null, null), new Main.bSTree<Integer>(4, null, null)), tree1);
    }

    @Test
    void greatestLowerBound(){
        Main.bSTree<Main.Spot> tree1 = new Main.bSTree<Main.Spot>(
                new Main.Spot("", 90, 180), new Main.bSTree<Main.Spot>(
                        new Main.Spot("", 60, -150), null, null),
                new Main.bSTree<Main.Spot>(new Main.Spot("", 40, 130), null, null));
        assertEquals(new Main.Spot("", 60, -150), Main.greatestLowerBound(tree1, 120));
    }

}
