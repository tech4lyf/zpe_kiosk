library numpad;

import 'package:flutter/material.dart';

class NumPadMob extends StatelessWidget {
  const NumPadMob({
    Key? key,
    required this.onTap,
    required this.isPax,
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

  // VALUE FOR MAIN AXIS SPACING OF NumPadMob
  final double? mainAxisSpacing;

  final bool isPax;

  // VALUE FOR CROSS AXIS SPACING OF NumPadMob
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

  // COLOR FOR NumPadMob WIDGET BACKGROUND COLOR
  final Color? backgroundColor;

  // VALUE FOR NUMBER TEXT SIZE - WON'T WORK IF YOU PROVIDE clearIcon
  final double? iconSize;

  final bool? isClicked;

  @override
  Widget build(BuildContext context) {
    /****************************
     * DEFAULT VALUES
     ****************************/
    var size = MediaQuery.of(context).size;
    const values = [1, 2, 3, 4, 5, 6, 7, 8, 9];
    var mSpacing = isPax?size.width*0.025:size.width * 0.06;
    var cSpacing = isPax?size.width*0.090:size.height * 0.06;

    return Container(
      height:isPax?size.height*0.65: size.height * 0.45,
      padding: const EdgeInsets.symmetric(horizontal: 50, vertical: 20),
      color: backgroundColor ?? Colors.transparent,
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
              color: themeColor ?? Colors.white,
            ),
          ),

          numItem(value: 0, onTap: onTap),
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
          // THE CLEAR OR DELETE BUTTON

        ],
      ),
    );
  }

  Widget numItem({
    required int value,
    required Function onTap,
    Widget? widget,
  }) {
    var textSize = 38.0;
    var _buttonSize = 40.0;
    return InkWell(
      onTap: (() => onTap(value)),
      child: Container(
        width: buttonSize ?? _buttonSize,
        height: buttonSize ?? _buttonSize,
        decoration: numItemDecoration ??
            BoxDecoration(
                border: Border.all(
                  color: themeColor ?? Colors.blueGrey,
                  width: 0.6,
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
                      color: themeColor ?? Colors.blueGrey,
                    ),
              ),
        ),
      ),
    );
  }
}