var app = angular.module('app8', []);
app.controller('ctrl8', function($scope) {
    $scope.reverse = function(str) {
        return str.split("").reverse().join("");
    };
});
