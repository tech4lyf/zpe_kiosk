import 'dart:convert';
import 'dart:developer';
import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

class L10n {
  static Map<String, String> _localizedStrings = {};

  static Future<void> load(Locale locale) async {
    String jsonString =
    await rootBundle.loadString('assets/l10n/${locale.languageCode}.json');
    log("JSON STR::$jsonString");
    Map<String, dynamic> jsonMap = json.decode(jsonString);

    _localizedStrings =
        jsonMap.map((key, value) => MapEntry(key, value.toString()));
  }

  static String translate(String key) {
    return _localizedStrings[key] ?? key;
  }
}
