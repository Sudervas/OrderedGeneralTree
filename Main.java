import java.util.Iterator;
public class Main {
    public static void main(String[] args) {
        //creating ordered general tree object with called tree
OrderedGeneralTree<String>tree=new OrderedGeneralTree<>();
//adding the root to tree and returns position value declared to root
Position<String>root=tree.addRoot("A");
////adding a child to root and returns position value declared to first child
Position<String>firstChild=tree.addChild(root,"B");
//adding a child to root and returns position value declared to nextChild1
// it is nextSibling of B
Position<String>nextChild1=tree.addChild(root,"C");
//adding a child to root and returns position value declared to nextChild2
// it is nextSibling of C
Position<String>nextChild2=tree.addChild(root,"D");
//adding a child to firstChild and returns position value declared to firstChild1
Position<String>firstChild1= tree.addChild(firstChild,"E");
//adding a child to firstChild and returns position value declared to nextChild3
// it is nextSibling of E
Position<String>nextChild3= tree.addChild(firstChild,"F");
//adding a child to nextChild2 and returns position value declared to firstChild2
// it is nextSibling of B
Position<String>firstChild2= tree.addChild(nextChild2,"G");
//displaying tree with preorder traversal
tree.displayTree();
//it returns root's element
System.out.print("Root of the tree:"+tree.root().getElement());
//it returns tree's size
System.out.print("\nSize of the tree:"+tree.size());
//it returns boolean variable if tree is empty returns true
// returns false otherwise
System.out.print("\nThe tree is empty:"+tree.isEmpty());
//it returns G's parent element
System.out.print("\nParent of G:"+tree.parent(firstChild2).getElement());
//it returns children of B
System.out.print("\nChildren of B:");
//children method returns the arraylist that includes positions
// for each loop stock of positions and prints their element
for(Position<String> children: tree.children(firstChild)){
    System.out.print(children.getElement()+" ");
}
//it returns given position is internal or not
//if it is internal return true otherwise return false
System.out.print("\nC is internal:"+tree.isInternal(nextChild1));
//it returns given position is external or not
//if it is internal return true otherwise return false
System.out.print("\nG is external:"+tree.isExternal(firstChild2));
//it returns boolean variable if given position is root returns true
// returns false otherwise
System.out.print("\nE is root:"+tree.isRoot(firstChild1));
//this method returns number of children that given position
System.out.print("\nNumber of children B is:"+tree.numChildren(firstChild));
//positions method returns positions of tree's elements
// this for each loop stock them with list and return position's elements
System.out.print("\nPositions of tree with preorder traversal:\n");
for(Position<String> position: tree.positions()){
    System.out.print(position.getElement()+" ");
}
//this method returns depth of given position
System.out.print("\ndepth of F:"+tree.depth(nextChild3));
//iterator method returns an iterable structure to travel positions after
System.out.print("\nIterable list of tree with preorder traversal:\n");
//iterator object is constituted
Iterator<String>iterator= tree.iterator();
//if the iterator has next value
while(iterator.hasNext()){
    //prints the element
    System.out.print(iterator.next()+" ");
}
//this method removes the given position and return removed element
System.out.println("\nRemove the B:"+tree.remove(firstChild));
System.out.println("After removing tree's current display");
//after removing the element displaying the tree
tree.displayTree();



    }
}