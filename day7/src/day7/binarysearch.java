package day7;

public class binarysearch {
	public static void main(String arge[])
	{
		
	int [] nums= {1,2,4,5,6};
	int target=6;
	System.out.println(search(nums,target));
	}
static int search(int[] nums, int target) {
	        int s=0;
	        int e=nums.length-1;
	        while(s<=e)
	        {
	            int mid=s+(e-s)/2;
	            if(nums[mid]>target)
	            {
	                e=mid-1;

	            }
	            else if(nums[mid]<target)
	            {
	                s=mid+1;
	            }
	            else
	            {
	                return mid;
	            }
	        }
	        return -1;
	    }
	}



