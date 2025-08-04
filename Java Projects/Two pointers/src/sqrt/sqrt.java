package sqrt;

public class sqrt {
    public static int cal(int a){
        int l=0;
        int r=a;
        int ans=0;

        while(l<=r){
            int mid= (l+r)/2;
            long sq= (long)mid*mid;
            if (mid*mid== a) return mid;
            else if (sq<a) {l=mid+1;
            ans= mid;}
            else r= mid-1;

            }
        return ans;
        }

        public static void main(String args[]){

        int b=14;
        int f = cal(b);
        if(f!=-1) System.out.println("sqrt= "+f);
        else System.out.println("error with cde");
        }
    }

