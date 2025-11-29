package HW_1;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		

		Scanner scan = new Scanner(System.in);
        BinarySearchTree bst = new BinarySearchTree();
        int count = 0;
        String word=null;
        String rest=null;
        while(count<10) {
        	
        	String input = scan.nextLine();
        	int i = input.indexOf(' ');
        	if(i==-1) {
        		word = input;
        	}else {
        	 word = input.substring(0, i);
        	 rest = input.substring(i+1);
        	}
        	
        	if(word.equals("CONSTRUCT")) {
        		rest=rest.substring(1, rest.length()-1);
        		
        		String[] temp = rest.split(",");
        		int[] numbers = new int[temp.length];
        		for(int n = 0; n < numbers.length; n++) {
        			   numbers[n] = Integer.parseInt(temp[n]);
        			   
        			}
        		
        		bst.construct(numbers);
    
        		
        		
        	}else if(word.equals("INSERT")) {
        		int value =Integer.parseInt(rest);
        		bst.insert(value);
        		System.out.println("The parent of "+value+" is "+bst.getParent());
        		
        		
        		
        	}else if(word.equals("LIST")) {
        		bst.list();
        		
        		
        	}else if(word.equals("PARENT")) {
        		int value = Integer.parseInt(rest);
        		if(value==bst.getRoot()) {
        			System.out.println("It is a root node");	
        			}else {
        				bst.parent(value);
        				System.out.println("The parent of "+value+" is "+bst.getParent());
        				
        				
        			}
        		
        	}else if(word.equals("DELETE")) {
        		
        		int value = Integer.parseInt(rest);
                bst.delete(value);
        		
        	}
        	      	
        	
        	count++;
        }
        
	}

}
