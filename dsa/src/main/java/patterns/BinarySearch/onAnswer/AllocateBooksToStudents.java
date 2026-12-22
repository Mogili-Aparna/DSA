package patterns.BinarySearch.onAnswer;

import java.util.Scanner;

/*
ALLOCATE MINIMUM NUMBER OF PAGES:

Given number of pages in n different books and m students.
The books are arranged in ascending order of number of pages.
 Every student is assigned to read some consecutive books.
 The task is to assign books in such a way that the maximum number of pages assigned to a student is minimum.

Example :

Input : pages[] = {12, 34, 67, 90}
        m = 2
Output : 113
Explanation:
There are 2 number of students. Books can be distributed
in following fashion :
  1) [12] and [34, 67, 90]
      Max number of pages is allocated to student
      2 with 34 + 67 + 90 = 191 pages
  2) [12, 34] and [67, 90]
      Max number of pages is allocated to student
      2 with 67 + 90 = 157 pages
  3) [12, 34, 67] and [90]
      Max number of pages is allocated to student
      1 with 12 + 34 + 67 = 113 pages

Of the 3 cases, Option 3 has the minimum pages = 113.

 */
public class AllocateBooksToStudents {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter the total number of books : ");
        int n = sc.nextInt();
        System.out.println("please enter the number of pages in each book: ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("please enter the total number of students : ");
        int m = sc.nextInt();
        sc.close();
        AllocateBooksToStudents allocateBooksToStudents =new AllocateBooksToStudents();
        try {
            System.out.println("Each Student Should read Minimum of : "+allocateBooksToStudents.getMinPagesToRead(arr,m)+" pages");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
    long getMinPagesToRead(int[] pagesInEachBook,int noOfStudents) throws IllegalArgumentException {
        if(pagesInEachBook.length == 0)throw new IllegalArgumentException("books Array can't be empty");
        if(noOfStudents<1)throw new IllegalArgumentException("no. of students value can't be less than 1");
        if(pagesInEachBook.length<noOfStudents)
            throw new IllegalArgumentException("number of books to read can't be less than no. of students");
        long low = getMaxNoOfPages(pagesInEachBook); // as we assign mid-1 value to low so i gave it also as long
        long high = getSumOfPages(pagesInEachBook);//long as it might exceed integer byte size
        long mid ; // as high is long variable used long as we calculate int using long variable
        long minPagesToread = -1L;// as we assign mid+1 value to low so i gave it also as long
        while(low<=high)
        {
            mid = low+(high-low)/2;
            if(isValid(mid,pagesInEachBook,noOfStudents)){
                minPagesToread =mid;
                high = mid-1;//if valid find minimum
            }
            else {
                low = mid+1;//if not search, we have to decrease the number of students so ,
                // we have to increase the no. of pages to read to we move to right half of the array
            }
        }
        return minPagesToread;
    }

    //O(n)
    private boolean isValid( long pagesToRead, int[] pagesInEachBook, int noOfStudents) {
        int students=1;
        long sumOfPages=0;
        for(int i = 0; i < pagesInEachBook.length; i++) {
            // don't need this check because low is initialized to the maximum individual book size.
            // Binary search will never test a capacity smaller than that.
            // Keeping it makes isValid() independently robust, even if someone calls it with an arbitrary capacity.
            if(pagesInEachBook[i]>pagesToRead)return false;
            sumOfPages+=pagesInEachBook[i];
            if(sumOfPages>pagesToRead){
                students++;
                sumOfPages = pagesInEachBook[i];//reset as new student will start from 0 pages and current book will be assigned to him
                if(students>noOfStudents){
                    return false;
                }
            }
        }
        return true;
    }

    //Time - O(n)
    int getMaxNoOfPages(int[] pagesInEachBook){
        int maxNoOfPages = Integer.MIN_VALUE;
        for (int i = 0; i < pagesInEachBook.length; i++) {
            if(pagesInEachBook[i]<0) throw new IllegalArgumentException("no. of pages in a book can't be less than 0");
            maxNoOfPages = Math.max(maxNoOfPages,pagesInEachBook[i]);
        }
        return maxNoOfPages;
    }
    long getSumOfPages(int[] pagesInEachBook)
    {
        long sum = 0L;
        for (int i = 0; i < pagesInEachBook.length; i++) {
            sum += pagesInEachBook[i];
        }
        return sum;
    }
}
/*
* i/p : arr = [100],m=1 o/p :100
* i/p : arr = [20], m=2 o/p :20
* i/p : arr = [10,20,30,40] , m=4 o/p :40
*
* */
