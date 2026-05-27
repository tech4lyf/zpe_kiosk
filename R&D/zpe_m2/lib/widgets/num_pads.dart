library numpad;

import 'package:audioplayers/audioplayers.dart';
import 'package:flutter/material.dart';
import 'package:zpe_kiosk/constants/constants.dart';

class NumPad extends StatelessWidget {
  const NumPad({
    Key? key,
    required this.onTap,
    this.mainAxisSpacing,
    this.crossAxisSpacing,
    this.clearIcon,
    this.themeColor,
    this.textStyle,
    this.numItemDecoration,
    this.buttonSize,
    this.backgroundColor,
    this.iconSize,
    this.isClicked,
  }) : super(key: key);

  // TRIGGERED ON EACH BUTTON TAB, RETURNS THE BUTTON CLICKED INT OR 99 IF CLEAR BUTTON
  final ValueChanged<int> onTap;

  // VALUE FOR MAIN AXIS SPACING OF NUMPAD
  final double? mainAxisSpacing;

  // VALUE FOR CROSS AXIS SPACING OF NUMPAD
  final double? crossAxisSpacing;

  // OPTIONAL ICON FOR CLEAR BUTTON
  final Icon? clearIcon;

  // COLOR FOR THE WHOLE WIDGET THEME
  final Color? themeColor;

  // STYLE FOR THE TEXT ON THE NUMBER ITEM
  final TextStyle? textStyle;

  // DECORATION FOR THE NUMBER CONTAINER
  final Decoration? numItemDecoration;

  // VALUE FOR NUMBER ITEM SIZE
  final double? buttonSize;

  // COLOR FOR NUMPAD WIDGET BACKGROUND COLOR
  final Color? backgroundColor;
  final bool? isClicked;

  // VALUE FOR NUMBER TEXT SIZE - WON'T WORK IF YOU PROVIDE clearIcon
  final double? iconSize;

  @override
  Widget build(BuildContext context) {

    bool isAction=true;


    /****************************
     * DEFAULT VALUES
     ****************************/
    var size = MediaQuery.of(context).size;
    const values = [1, 2, 3, 4, 5, 6, 7, 8, 9];
    var mSpacing = size.width * 0.02;
    var cSpacing = size.height * 0.06;
    // ZRT3324867
    return Container(
      height: size.height * 0.6,
      padding: const EdgeInsets.symmetric(horizontal: 100, vertical: 10),
      // color: backgroundColor ?? Colors.white,
      color: backgroundColor ?? Colors.white,
      child: GridView.count(
        physics: const NeverScrollableScrollPhysics(),
        mainAxisSpacing: mainAxisSpacing ?? mSpacing,
        crossAxisSpacing: crossAxisSpacing ?? cSpacing,
        crossAxisCount: 3,
        children: [
          ...List.generate(
            values.length,
                (index) => numItem(value: values[index], onTap: onTap),
          ),
          numItem(
            value: 99,
            onTap: onTap,
            widget: Icon(
              Icons.backspace_outlined,
              size: iconSize ?? 30,
              // color: themeColor ?? Colors.blueGrey,
              color: Colors.white,
            ),

          ),

          numItem(value: 0, onTap: onTap),

          // THE CLEAR OR DELETE BUTTON
          numItem(
            value: 101,
            onTap: onTap,
            widget: Icon(
              Icons.check,
              size: iconSize ?? 30,
              // color: themeColor ?? Colors.blueGrey,
              color: Colors.white,
            ),
          ),
        ],
      ),
    );
  }

  Widget numItem({
    required int value,
    required Function onTap,
    Widget? widget,
  }) {
    var textSize = 48.0;
    return Material(
      color: Colors.transparent,
      child: InkWell(

        splashColor: Colors.white.withOpacity(0.5), // Customize splash color
        highlightColor: Colors.white.withOpacity(0.2), // Customize highlight color
        borderRadius: BorderRadius.circular(20.0), // Match with the Card's borderRadius
        onTap: (() async {
          final player = AudioPlayer();
          // await player.play(AssetSource("audio/keytap.wav"));
          onTap(value);
        }),

        onHover: (value){
          print(value);

        },
        child: Padding(
          padding:EdgeInsets.all(5),
          child: Container(
            width: 10,
            height: 10,
            decoration: numItemDecoration ??
                BoxDecoration(
                    border: Border.all(
                      // color: themeColor ?? Colors.blueGrey,
                      color: Colors.white,
                      width: 2,
                      style: BorderStyle.solid,
                    ),
                    color: value==99?Colors.red:value==101?Colors.green:Colors.white,
                    borderRadius: const BorderRadius.all(Radius.circular(20))),
            child: Center(
              child: widget ??
                  Text(
                    "$value",
                    style: textStyle ??
                        TextStyle(
                          fontSize: textSize,
                          fontWeight: FontWeight.bold,
                          // color: themeColor ?? Colors.blueGrey,
                          color: AppColors.primaryColor
                        ),
                  ),
            ),
          ),
        ),
      ),
    );
  }
}
