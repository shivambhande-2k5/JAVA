package OOP.GENERICS;

public class Box<T> {
    /* 
      T matlab type !
      hum isme kuch bhi datatypes rakh sakte hai 
      toh yaha pe hame nhi pata hai ki konsa datatype store hai 
      isiliye humne <T> use kiya hai !!
    */

    T item ; 
    
    public void setItem(T item){     // data lega kisi bhi type ka 
        this.item = item ;

    }

    public T getItem(){             
        return this.item ;
    }



    
}
