package Day2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Present {
    private int length;
    private int width;
    private int height;

    public Present(int length, int width, int height){
        this.length = length;
        this.width = width;
        this.height = height;
    }

    public Present(String dimension){
        String[] dimensionArray = dimension.split("x");
        if (dimensionArray.length != 3) throw new RuntimeException("Invalid dimension : " + dimension);
        this(Integer.parseInt(dimensionArray[0]), Integer.parseInt(dimensionArray[1]), Integer.parseInt(dimensionArray[2]));
    }

    public int getWrappingPaperDimension(){
        //2*l*w + 2*w*h + 2*h*l + SmallestSide
        return ((2 * getLengthWidth()) + (2 * getWidthHeight()) + (2 * getHeightLength()) + calculateSmallestSide());
    }

    private int getLengthWidth(){
        return length * width;
    }
    private int getWidthHeight(){
        return width * height;
    }
    private int getHeightLength(){
        return height * length;
    }

    private int calculateSmallestSide(){
        return Integer.min(getLengthWidth(), Integer.min(getWidthHeight(), getHeightLength()));
    }

    public int getWrappingPaperPerimeter(){
        //l*w*h + SmallestPerimeter
        return (getLengthWidthHeight() + calculateSmallestPerimeterSide());
    }

    private int getLengthWidthHeight(){
        return length * width * height;
    }

    private int calculateSmallestPerimeterSide(){
        List<Integer> listOfDimension = new ArrayList<>();
        listOfDimension.add(length);
        listOfDimension.add(width);
        listOfDimension.add(height);
        Collections.sort(listOfDimension);
        return ((2 * listOfDimension.get(0)) + (2 * listOfDimension.get(1)));
    }

}
