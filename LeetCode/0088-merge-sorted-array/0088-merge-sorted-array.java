class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // can you explain me what this for loop does?? this first for loop?
        // YESSS run it
        for(int j=0;j<n ;j++){
            nums1[m+j]=nums2[j];
        }
        Arrays.sort(nums1); 
    }   //for each iteration nums2[i] is assigned to nums1[i]
    
} 
// yaa thanks 
//you get it???

// its not optimal btw so lets think of optimal okay?ok hello????
//  come to line 48
// WHATEVER YOU THOUGHT IS CORRCT BUT THERE ARE MISTAKES, CAN YOU DRY RUN????
// if this is first time ill explain dry run you want me to explain? like dry run
//         i know how to do just give example m
        
// test case : nums1 = [1,2,3,0,0,0]
//                     0,1,2,3
// , m = 3, nums2 = [2,5,6], n = 3
// do it for this: 
// j=0;
// nums2[m]=nums[0] 3+0=3 here is a mistake the position is not there 
// nums2[m]=nums[0] instead of this it should be nums2[m+i]=nums[0]
// so for j=0;
// nums[m+j]=nums[j];
// nums[3+0]=nums[0]
//  yess exactlyy you forgot nums1 or nums2 mentioning hope you know it, write the code then
// swaping right?
// no just insert all elements of nums2 in nums1 where there are zero then sort thats it
// ok
// with logic of swaping inserting is possible ?right

// what do you mean by swap??
// ill explain wait

// [1,2,3,0,0,0] [2,5,6]
//  0,1,2,3,4,5   0,1,2    INDICES
// these two arrays right
// now you have to fill all the zeros with nums2 element right so, you have to remove zero and keep 2
// if i=0;
// like in this way temp=arr[i]
// yes yes yes hold on i get it what you mean

// this is the task right :

// HEREEEEE yaa heyy from line 40 read you understand whats happening 

// did you remember our code fails if swap or assign values from front right??yes
// think of something we can insert values into nums1 such a way tha we should not loose the nums1 value and also, values should be inserted in an order

// think of for 20min, if you get text me, if no i will explain ok 
// what if we compare the elements of the two arrays one by one and store them in new array 

// yeah but see read the question first, it ask you to to inplace 
// "The final sorted array should not be returned by the function, but instead be stored inside the array nums1" read this line

// okay so i get it what you meant, create a n + m size array
// compare each value store it in temp array
// and copy temp array values to nums1 array


// AM I CORRECT??haa

// you can do that, its another approach it will work for sure, but think of something doing it in O(n + m)
// can i give you a hint?yes heyyy sorry so, instead of adding elements from front can you think of adding elements from back?? try to replace zeros with bigger values??

// did you get it what i mean?yes the left out elements after comparing will be added in back right  i ddidnt get it, if you try to add from back elements will be added in decreasing order, when i and j both pointer reaches 0 then all the elements will be added in nums1 

// -> from nums1[3] you have to inserrt nums2[0]
// if you swap what will happen 
//  [1,2,3,2,0,0] [0,5,6]
//   0,1,2,3,4,5   0,1,2
    
    
//   this will be the result array after swapping first element
//   you dont have to swap 
//     nums1[m]=nums2[i]; this!! yeah but there is an errory
    
//   so,  instead of swapping you can just assign nums2[0] value to nums1[3] thats it understand ??
//   if you assign the array looks like this :
//   [1,2,3,2,0,0] [2,5,6]
//    0,1,2,3,4,5   0,1,2
    
//    next iteration you assign nums1[4] = nums2[1]
//    [1,2,3,2,5,0] [2,5,6]
//    0,1,2,3,4,5   0,1,2
    
//    next iteration you assign nums1[5] = nums2[2]
//    [1,2,3,2,5,6] [2,5,6]
//    0,1,2,3,4,5   0,1,2
    
    
//    at the end your nums1 looks like this : [1,2,3,2,5,6] sort this using inbuild funtions Arrays.sort(nums1) done thats it 
    
//    did you understand??
//    yesss!
    
//    now write the code
// okay so while return nums1 array, the nums1 array should be sorted


// what is the brute force you can think of??
// do you have any solutions in your mind??
// i thought of checking array 1 and array 2 elements like first element of arr1 and arr2  

// yeah its correct but lets say we have this array nums1 = [1,2,3,0,0,0], nums2 = [2,5,6]

// now you will check the first element from each array nums1[0] nums2[0] ie 1 < 2

// so you wont do anything move the nums1 pointer by one


// now you will check nums1[1] and nums2[0] ie 2 2

// this is what you thought right???haa
// okay that works normally but ill give you test case why it fails in this question


// nums1 = [4,10,13,0,0,0], nums2 = [2,5,6] output = [2, 4, 5, 6, 10, 13]

// now lets dry run

// nums1[0] = 4, nums2[0] = 2
// 4 <= 2 fails what will you do to first array??
// if you replace the first element in nums1 ie [2, 10, 13, 0, 0, 0] you will loose the first element ie 4 but you shouldnt loose that

// if you swap nums1[0] and nums2[0] nums1 = [2,10,13,0,0,0] nums2 = [4,5,6]  in this test case it looks fine but it fail when ill give you test case


// example :  nums1 = [10,17,23,0,0,0] nums2 = [2,5,6]

// nums1[0] = 10, nums2[0] = 2
// if you swap nums1 = [2,17,23,0,0,0] nums2 = [10,5,6]

// now nums2 is not in sorted nature you cant merge

// did you understand where your thinking fails for this particular problem??yes yes!!

// dont go for optimal, whatever you thought is correct but little bit change its nice you thought about optimal approach and 90% is correct your approach 


// did you think of brute force first???
// i said you right what i thought thts it


// okay so ill explain from brute force to optimal 


// one thing you can do is you can insert nums2 element in nums1 and the use inbuilt sort function and return sorted array
// did you get it????? i dont want to use inbuilt because if iam not that perfect hope u understood
// yeah yeah i get it, but see whenever anyone is solving a problem first they will go with brute force

// even i do, everyone does, doing brute force is not bad, you should have a basic idea of brute force approach for every problem okay??ok can you able to write the brute force code?i will try go in the merge function try to write it