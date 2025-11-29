package HW_1;

public class BinarySearchTree  {

	Node root;
	Node parent;
	
	
	void delete(int value) {
		
		Node parent = null;
        Node currentNode = root;


        while (currentNode != null && currentNode.key != value) {
            parent = currentNode;
            if (value < currentNode.key)
                currentNode=currentNode.left;
            else
                currentNode=currentNode.right;
        }


       
        if (currentNode.left == null)
            replaceNode(parent, currentNode, currentNode.right);
        else if (currentNode.right == null)
            replaceNode(parent, currentNode, currentNode.left);
        
        else {
            
            Node tmp = currentNode.right;
            Node tmpParent = currentNode;
            while (tmp.left != null) {
                tmpParent = tmp;
                tmp = tmp.left;
            }

            
            if (tmpParent != currentNode) {
                replaceNode(tmpParent, tmp, tmp.right);
                tmp.right = currentNode.right;
            }

            tmp.left = currentNode.left;
            replaceNode(parent, currentNode, tmp);
        }
    }

     void replaceNode(Node parent, Node oldNode, Node newNode) {
        if (parent == null) {
            root = newNode;
            System.out.println("Root changed. The new root is "+ newNode.key);
        }
        else if (oldNode == parent.left)
            parent.left = newNode;
        else
            parent.right = newNode;
    }
		
	
	
	
	
	
	void parent(int value) {
		
		Node currentNode=root;
		
		while(currentNode!=null) {
			 
	    	
	    
		  if(value < currentNode.key) {
			  parent=currentNode;
					currentNode = currentNode.left;
					if(currentNode.key==value) {
					currentNode=null;	
					}
					
				}else if(value > currentNode.key) {
					parent=currentNode;
					currentNode = currentNode.right;
						if(currentNode.key==value) {
							currentNode=null;
						}					
				}    
			}		 
	}
	
	
	
	void construct(int[] value){
		 for(int i=0;i<value.length;i++) {
			 
			 insert(value[i]);
			
		 }
		
		
	}
	
	void insert(int value) {
		
		if(root==null) {
			root = new Node(value);
			
		}else {
			Node currentNode=root;
			
			while(currentNode!=null) {
				 parent=currentNode;
				
			if(value <= currentNode.key) {
				currentNode = currentNode.left;
			
				if(currentNode == null) {
					parent.left = new Node(value);
					
					
					
				}
				
			}else if(value > currentNode.key) {
				
				currentNode = currentNode.right;
				if(currentNode == null) {
					
					parent.right = new Node(value);
						
				    }
				}
			}		
		}	
	}
	
	void list() {
		inorderTraversal(root);
        System.out.println();
			
		}	
	
	
	private void inorderTraversal(Node root) {
        if (root != null) {
            inorderTraversal(root.left);
            System.out.print(root.key + " ");
            inorderTraversal(root.right);
        }
    }
	
	
	
	
	
	int getParent() {
		return this.parent.key;
	}
	int getRoot() {
		return this.root.key;
	}
}
