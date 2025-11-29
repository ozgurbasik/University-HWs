function composite(BackGround, ForeGround, ForeGroundOpacity, ForeGroundPosition) {
    var bgData = BackGround.data;
    var fgData = ForeGround.data;
    var width = BackGround.width;
    var height = BackGround.height;
    
    var x_start_index = Math.max(ForeGroundPosition.x, 0);
    var y_start_index = Math.max(ForeGroundPosition.y, 0);

    var x_end_index = Math.min(ForeGroundPosition.x + ForeGround.width, width);
    var y_end_index = Math.min(ForeGroundPosition.y + ForeGround.height, height);


    for (var y = y_start_index; y < y_end_index; y++) {
        for (var x = x_start_index; x < x_end_index; x++) {

            var bgRowStaringIndex = y * width;
            var bgEachPixelData = (bgRowStaringIndex + x) * 4;

            var fgRowStartingIndex = (y - ForeGroundPosition.y) * ForeGround.width;
            var fgEachPixelData = (fgRowStartingIndex + (x - ForeGroundPosition.x)) * 4;

            var bgEachPixelAlpha = bgData[bgEachPixelData + 3] / 255;  // 3 to accsess alpha value
            var fgEachPixelAlpha = fgData[fgEachPixelData + 3] / 255; 

            var compositePixelAlpha = fgEachPixelAlpha * ForeGroundOpacity;

             for (var a = 0; a <= 2; a++) {
             var bgEachPixelColor = bgData[bgEachPixelData + a] / 255; // 0,1,2 color chanels 
             var fgEachPixelColor = fgData[fgEachPixelData + a] / 255; 
             var blendedColor = (fgEachPixelColor* compositePixelAlpha + bgEachPixelColor * (1 - compositePixelAlpha));
             bgData[bgEachPixelData + a] = Math.round(blendedColor * 255);
            }
            bgData[bgEachPixelData + 3] = Math.round((1 - (1 - fgEachPixelAlpha) * (1 - bgEachPixelAlpha)) * 255);
         }
     }
}
