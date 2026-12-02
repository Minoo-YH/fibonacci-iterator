package iterator.fibonacci;

import java.util.Iterator;
 //The Sequence interface defines a method for creating an iterator.
public interface Sequence {

    // Returns an iterator for the sequence
    Iterator<Integer> iterator();
}