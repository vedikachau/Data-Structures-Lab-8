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
        Main.bSTree<Main.Spot> tree1 = new Main.bSTree<Main.Spot>(new Main.Spot("", 90, 150), new Main.bSTree<Main.Spot>(
                new Main.Spot("", 90, 140), null, null), null);
        assertEquals(new Main.bSTree<Main.Spot>(new Main.Spot
                ("", 90, 150), new Main.bSTree<Main.Spot>
                (new Main.Spot("", 90, 140), new Main.bSTree<Main.Spot>
                        (new Main.Spot("", 90, 120), null, null), null), null), Main.insert(tree1, new Main.Spot("", 90, 120)));
    }

    @Test
    void search() {
        Main.bSTree<Main.Spot> tree1 = new Main.bSTree<Main.Spot>(new Main.Spot("", 90, 150), new Main.bSTree<Main.Spot>(
                new Main.Spot("", 90, 140), new Main.bSTree<Main.Spot>
                (new Main.Spot("", 90, 120), null, null), null), new Main.bSTree<Main.Spot>(
                new Main.Spot("", 90, 170), null, null));
        assertEquals(new Main.Spot("", 90, 120), Main.search(tree1, new Main.Spot("", 90, 120)));
    }

    @Test
    void search2() {
        Main.bSTree<Main.Spot> tree1 = new Main.bSTree<Main.Spot>(new Main.Spot("", 90, 150), new Main.bSTree<Main.Spot>(
                new Main.Spot("", 90, 140), null, null), new Main.bSTree<Main.Spot>(
                new Main.Spot("", 90, 170), null, null));
        assertEquals(null, Main.search(tree1, new Main.Spot("", 90, 160)));
    }

    //case with no children
    @Test
    void delete() {
        Main.bSTree<Main.Spot> tree1 = new Main.bSTree<Main.Spot>(new Main.Spot("", 90, 150),
                new Main.bSTree<Main.Spot>(new Main.Spot("", 90, 140), null, null), null);
        assertEquals(new Main.bSTree<Main.Spot>(new Main.Spot("", 90, 150), null, null), Main.delete(tree1, new Main.Spot("", 90, 140)));
    }

    //case with one child
    @Test
    void delete2() {
        Main.bSTree<Main.Spot> tree1 = new Main.bSTree<Main.Spot>(new Main.Spot("", 90, 150), new Main.bSTree<Main.Spot>(
                new Main.Spot("", 90, 140), new Main.bSTree<Main.Spot>
                (new Main.Spot("", 90, 120), null, null), null), null);
        assertEquals(new Main.bSTree<Main.Spot>(new Main.Spot
                ("", 90, 150), new Main.bSTree<Main.Spot>
                (new Main.Spot("", 90, 120), null, null), null), Main.delete(tree1, new Main.Spot("", 90, 140)));
    }

    //case with two children
    @Test
    void delete3() {
        Main.bSTree<Main.Spot> tree1 = new Main.bSTree<Main.Spot>(new Main.Spot("", 90, 150), new Main.bSTree<Main.Spot>(
                new Main.Spot("", 90, 140), new Main.bSTree<Main.Spot>
                (new Main.Spot("", 90, 120), null, null), new Main.bSTree<Main.Spot>
                (new Main.Spot("", 90, 145), null, null)), null);
        assertEquals(new Main.bSTree<Main.Spot>(new Main.Spot
                ("", 90, 150), new Main.bSTree<Main.Spot>
                (new Main.Spot("", 90, 120), null, new Main.bSTree<Main.Spot>
                        (new Main.Spot("", 90, 145), null, null)), null), Main.delete(tree1, new Main.Spot("", 90, 140)));
    }

    @Test
    void greatestLowerBound(){
        Main.bSTree<Main.Spot> tree1 = new Main.bSTree<Main.Spot>(
                new Main.Spot("", 90, 120), new Main.bSTree<Main.Spot>(
                        new Main.Spot("", 60, -150), null, null),
                new Main.bSTree<Main.Spot>(new Main.Spot("", 40, 130), null, null));
        assertEquals(new Main.Spot("", 60, -150), Main.greatestLowerBound(tree1, -140));
    }

}
