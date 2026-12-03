/**
 * @param {Array} arr
 * @param {number} size
 * @return {Array}
 */
var chunk = function(arr, size) {
    const ch = [];
    if(arr.length==0) return arr;
    for( let i=0;i<arr.length;i+=size){
        ch.push(arr.slice(i,i+size));
    }
    return ch;
};
