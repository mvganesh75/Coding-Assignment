// Define the AngularJS module
var app = angular.module("myApp", []);

// Register a controller inside the module
app.controller("MainController", function ($scope) {
  $scope.title = "AngularJS Module, Controller & Directive";
  $scope.studentName = "Karthik";
});

// Register a custom directive inside the module
app.directive("welcomeBanner", function () {
  return {
    restrict: "E",
    template: "<div style='padding:10px;background:#eef6ff;border-left:4px solid #2b6cb0;'>Welcome to JALA Academy, {{ studentName }}! (Rendered by custom directive)</div>"
  };
});
