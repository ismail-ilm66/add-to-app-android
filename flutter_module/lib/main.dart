import 'package:flutter/material.dart';
import 'package:flutter_module/splash_page.dart';

import 'flutter_page.dart';

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      initialRoute: '/splash',
      routes: {
        '/splash': (context) => const SplashPage(),
        '/feature': (context) => const FlutterPage(),
      },
    );
  }
}