import 'package:flutter/material.dart';

class BackBtn extends StatelessWidget {
  final String title;
  const BackBtn({super.key, required this.title});


  @override
  Widget build(BuildContext context) {
    return Row(
      mainAxisAlignment: MainAxisAlignment.start,

      children: [
        IconButton(onPressed: (){Navigator.pop(context);}, icon: Icon(Icons.arrow_back,color: Colors.white,)),
        Text("$title",style: TextStyle(
            color: Colors.white
        ))
      ],
    );
  }
}
