var app = angular.module('app7', []);
app.controller('ctrl7', function($scope) {
    $scope.count = 0;
    $scope.increment = function() { $scope.count++; };
});
