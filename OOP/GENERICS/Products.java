package OOP.GENERICS;

public class Products<T , U> {       // T,U,V,W,X .......

    T item ;
    U price;


    Products(T item , U price) {

        this.item = item;
        this.price = price ;

    }
        public T getItem(){
            return this.item;

        }
        public U getPrice(){

        return this.price ;
    }
    
}
