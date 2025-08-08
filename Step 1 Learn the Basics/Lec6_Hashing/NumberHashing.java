//Given array [1,2,1,3,2] Count the occurance of each of the array elements

// Brute Force Approach -> In this approach we have to use different for loop for differnt elements in the array so Time Complexity O(K*N) if length of the query becomes large like !0^5 the time Complexity O(10^10) -. Very Large

class NumberHashing {
	public static void main(String[] args){
		int arr[] = {1,2,3,4,1,2,3};
		int number = 2;
		System.out.println(f(number,arr));
	}
	static int f(int number, int[] a) {
		int count = 0;
		for(int i = 0; i< a.length; i++) {
			if( a[i] == number) {
				count = count + 1;
			}
		}
		return count;
	}
}

// Optimal Approach using Hashing -> Hashing = the combination of the steps, pre-storing, and fetching. 
// Steps =  Step 1 (Pre- Storing) - Create a array iterate the original array and increate the frequency in the new created array -> Step 2(Fetching)

import java.util.*;
class NumberHashing{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n;
		n = sc.nextInt();
		int[] arr = new int[n];
		for(int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}

		//Precompute Assuming size of array as 13
		int[] hash = new int[13];
		for(int i = 0; i < n; i++) {
			hash[arr[i]] += 1;
		}

		int q;
		q = sc.nextInt();
		while(q-- != 0) {
			int number;
			number = sc.nextInt();
			//fetching
			System.out.println(hash[number]);
		}
	}
}

