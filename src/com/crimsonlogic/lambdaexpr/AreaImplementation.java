package com.crimsonlogic.lambdaexpr;

import com.crimsonlogic.interfaces.areaoperations.CalcCircleArea;
import com.crimsonlogic.interfaces.areaoperations.CalcRectangleArea;
import com.crimsonlogic.interfaces.areaoperations.CalcTriangleArea;

public class AreaImplementation {




  public   CalcCircleArea circle=(int r)->{
        return Math.PI*r*r;
    };
  public   CalcRectangleArea rectangle=(int l, int b)->{
        return l*b;
    };
   public CalcTriangleArea triangle=(int h, int b)->{
        return 0.5*b*h;
    };


}
