
//importing the java's required classes
//to store elements
import java.util.ArrayList;
//to travel elements
import java.util.Iterator;
//general list structure
import java.util.List;
//this class is constituted the general tree structure
//it has various methods such as add root sibling or remove etc
public class OrderedGeneralTree<E> implements Tree<E> {
    //root is stored as a node and instantiated null
    protected Node<E> root = null;
//this Node class stores elements as a node
//implements position interface for use node's position later
    private static class Node<E> implements Position<E> {
        //instance variables of Node class
        private E element;//element of the node
        private Node<E> parent;//element's parent node
        private Node<E> nextSibling;//element's next sibling node
        private Node<E> firstChild;//element's first child node
         //constructor of node to declare element,nextSibling,firstChild,parent
        public Node(E element, Node<E> parent, Node<E> nextSibling, Node<E> firstChild) {
            this.element = element;
            this.nextSibling = nextSibling;
            this.firstChild = firstChild;
            this.parent = parent;
        }
         //return element's value
        public E getElement() {
            return element;
        }
        //change the element with given parameter
        public void setElement(E element) {
            this.element = element;
        }
        //returns parents node
        public Node<E> getParent() {
            return parent;
        }
        //change the parent with given parameter
        public void setParent(Node<E> parent) {
            this.parent = parent;
        }
        //returns next sibling's node
        public Node<E> getNextSibling() {
            return nextSibling;
        }
        //change the nextSibling with given parameter
        public void setNextSibling(Node<E> nextSibling) {
            this.nextSibling = nextSibling;
        }
         //returns first child's node
        public Node<E> getFirstChild() {
            return firstChild;
        }
       //change the firstChild with given parameter
        public void setFirstChild(Node<E> firstChild) {
            this.firstChild = firstChild;
        }
    }
    //end of the node class


    //this method returns given positions node
    //if position is not instance of node class throws IllegalArgumentException
    protected Node<E> validate(Position<E> p) throws IllegalArgumentException {
        //if position is not instance of node throws IllegalArgumentException
        if (!(p instanceof Node))
            throw new IllegalArgumentException("Not valid position type");
        //p is casting to node
        Node<E> node = (Node<E>) p;
        //if the node's parent is node
        //throw IllegalArgumentException because invalid
        if (node.getParent() == node)
            throw new IllegalArgumentException("p is no longer in the tree");
        return node;
    }
    //this method return root's position
    @Override
    public Position<E> root() {
        return root;
    }
    //this method returns the given position's parent's position
    @Override
    public Position<E> parent(Position<E> p) {
        //if the p is valid declared as node
        Node<E> node = validate(p);
        //returns node's parent
        return node.getParent();
    }
    //this method return boolean function if given position is internal or not
    @Override
    public boolean isInternal(Position<E> p) {
        //if p has at least one child
        //it indicates p is internal returns true
        return numChildren(p) > 0;
    }
    //this method return boolean function if given position is external or not
    @Override
    public boolean isExternal(Position<E> p) {
        //if the p has no child it indicates p is external returns null
        return numChildren(p) == 0;
    }
   //this method return boolean function if the given position is root or not
    @Override
    public boolean isRoot(Position<E> p) {
        return p == root;
    }
    //this method returns tree's size
    @Override
    public int size() {
        //count is initialized with 0
        int count = 0;
        //this for each loop stores positions it decrements count end of the loop
        for (Position p : positions())
            count++;
        //return count
        return count;
    }
    //this method return boolean function if the tree is empty or not
    @Override
    public boolean isEmpty() {
        //if the root is null tree is empty
        return root == null;
    }
    //this method returns given positions number of children
    @Override
    public int numChildren(Position<E> p){
        //count is initialized with 0
        int count=0;
        //this for each loop stores positions of children
        for(Position<E> children:children(p))
            //count is decrements end of the loop
            count++;
        //returns the count
        return count;
    }
    //this method returns iterable list children of given position
    @Override
    public Iterable<Position<E>> children(Position<E> p) {
        //arrayList is constituted to stores positions
        List<Position<E>> list = new ArrayList<>();
        //checks the given position is valid or not
        Node<E> node = validate(p);
        //if the nodes first child is not null
        //this if statement runs
        if (node.getFirstChild() != null) {
            //firstChildNode is declared
            Node<E> firstChild = node.getFirstChild();
            //added to the list
            list.add(firstChild);
            //if the first child's next sibling is not null
            //this if statement runs
            if (firstChild.getNextSibling() != null) {
                //nextSibling declared
                Node<E> nextSibling = firstChild.getNextSibling();
                //while nextSibling is not null this scope runs
                while (nextSibling != null) {
                    //added the list
                    list.add(nextSibling);
                    //nextSibling changed as a nextSibling
                    nextSibling = nextSibling.getNextSibling();
                }
            }
        }
        //returns the arrayList
        return list;
    }
    //this method returns positions
    @Override
    public Iterable<Position<E>> positions() {
        //call the preOrder method the return positions
        return preOrder();

    }
    //this method add root and returns its position
    public Position<E> addRoot(E e) {
        //if the tree is not empty return null
        if (!isEmpty())
            return null;
        //new node is constituted with element e
        //parent is null because of root
        //nextSibling is null because of root
        //firstChild is null because of not added
        Node<E> node = new Node<>(e, null, null, null);
        //root is changed as node
        root=node;
        return root;
    }
    //this method add child to given position with element e
    public Position<E> addChild(Position<E> p, E e) {
        //it checks the p is valid or not
        Node<E> parent = validate(p);
        //newChild node is constituted with element e
        //parent is given p's node
        Node<E> newChild=new Node<>(e,parent,null,null);
        //if parent is not null this scope runs
        if (parent != null) {
            //if parent's firstChild is null new child added as a firstChild
            if (parent.getFirstChild() == null) {
                //parent's firstChild setted
                parent.setFirstChild(newChild);
                //return the added child
                return newChild;
            }
            //parent's first child is not null temp value travel the nextSiblings
            //when nextSibling is null newChild added there
            Node<E>temp=parent.getFirstChild();
            while (temp.getNextSibling()!= null) {
                //temp is moving nextSiblings
                temp=temp.getNextSibling();
            }
            //tempNextSibling setted newChild
            temp.setNextSibling(newChild);
            //return added child
            return newChild;
        }
        return null;

    }

    //this method order positions of preorder with subtrees and added position's list
    //begins with root and their child to child
    private void preorderSubtree(Position<E> p, List<Position<E>> snapshot) {
        //given position is added the list
        snapshot.add(p);
        //p's children stored int the for each loop
        for (Position<E> c : children(p))
            //call the recursion method with position's children
            preorderSubtree(c, snapshot);
    }
    //this method return's elements with preorder traversal
    public Iterable<Position<E>> preOrder() {
        //arrayList is constituted
        List<Position<E>> snapshot = new ArrayList<>();
        //if the tree is not empty
        if (!isEmpty())
            //preorderSubtree method calls with position root
            preorderSubtree(root(), snapshot);
        //returns the list
        return snapshot;
    }
    //this method returns iterator
    @Override
    public Iterator<E> iterator() {
        //new arrayList is constituted
        List<E> elements = new ArrayList<>();
        //positions stored in loop
        for (Position<E> p : positions())
            //added the positions element in the list
            elements.add(p.getElement());
        //return the list with iterable stucture
        return elements.iterator();
    }
    //this method display tree with preorder traversal structure
    public void displayTree(){
        //for each loop stores positions with preorder traversal
        for(Position<E> position:preOrder()){
            //find each position's depth
            int depth=depth(position);
            //print dots size of depth
            for(int i=1;i<=depth;i++){
                System.out.print(". ");
            }
            //print the position's element
            System.out.print(position.getElement()+"\n");
        }
    }
    //this method calculates position's depth
    public int depth(Position<E>p){
        //if p is root depth is 0
        if(p==root())
            return 0;
        //if p is different from root call the recursion of position's parent until root
        else{
            return 1+depth(parent(p));
        }

    }
    //this method removes the given position's element
    //if the position is root returns null
    //otherwise,if removed elements have children they positional to their parent
    //and be sibling with if parent's has any sibling
    //their new parent is old parent's parent
    public E remove(Position<E>p){
        //node is checking valid or invalid and declared to node
        Node<E>node=validate(p);
        //removed element stores
        E removedElement=node.getElement();
        //if the node(position of p)is root returns null
        if(node==root())
            return null;
        //node's parent declared parent variable
       Node<E>parent=node.getParent();
       //node's first child declared currentChild variable
       Node<E>currentChild=parent.getFirstChild();
       //beforeChild variable declared null
       Node<E>beforeChild=null;
       //while currentChild is not equal to node
        //this scope runs
      while(currentChild!=node){
          //before child is currentChild
          //changes when end of the list
          beforeChild=currentChild;
          //currentChild is currentChild's next sibling
          //changes with end of the list
          currentChild=currentChild.getNextSibling();
      }
      //node's first child declared as a child variable
      Node<E>child=node.getFirstChild();
      //if beforeChild is null
        //this indicates removedElement is first child of parent
      if(beforeChild==null){
          //if the node's first child not equal to null
          if(child!=null)
              //node's parent's first child become node's first child
              parent.setFirstChild(child);
          //if the node has no children
          else
              //parent's first child become node's sibling
              parent.setFirstChild(node.getNextSibling());
      }
      //if before child not equal to null
      //this indicates removed element is internal child
      else{
          //if child not equal to null
          if(child!=null)
              //beforeChild's next sibling becomes the node's firstChild
              beforeChild.setNextSibling(child);
          //if the node has no children beforeChild's nextChild become node's nextChild
          else
            beforeChild.setNextSibling(node.getNextSibling());
      }
      //node's children's positions stored in position list
      for(Position<E>position:children(node)) {
          //children's positions checks the valid or invalid and converting the positions to node
          Node<E> children = validate(position);
          //every child's parent become node's parent
          children.setParent(parent);
          //if node has just only one child this scope runs
          if(children.getNextSibling()==null){
              //if the node has a next sibling:
              if(node.getNextSibling()!=null)
                  //child's next sibling become the node's next sibling
               children.setNextSibling(node.getNextSibling());
          }
      }
      //node's next sibling changes to null
      node.setNextSibling(null);
        //node's first child changes to null
        node.setFirstChild(null);
        //node's parent become node to if validate method calls the node
        //it throws exception because node is removed from the tree
      node.setParent(node);
      //returns the node's element
       return removedElement;

    }
}
