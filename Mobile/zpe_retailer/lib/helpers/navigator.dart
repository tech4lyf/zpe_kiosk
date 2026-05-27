import 'package:flutter/material.dart';
import 'package:flutter/widgets.dart';

void navigate(BuildContext context,Widget page,bool canBack){
  if(canBack) {
    Navigator.push(context, MaterialPageRoute(builder: (context) => page));
  }
  else{
    Navigator.pushReplacement(context, MaterialPageRoute(builder: (BuildContext context) => page));

  }
}