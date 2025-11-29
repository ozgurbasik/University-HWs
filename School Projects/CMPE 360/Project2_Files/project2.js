
function GetTransform(positionX, positionY, rotation, scale) {
    const x = positionX;
    const y = positionY;
// Convert degrees to radians
    const rad = (-rotation * Math.PI) / 180; 
    const cos = Math.cos(rad);
    const sin = Math.sin(rad);
// Applying Scale and Rotation
    const m_11 = scale * cos ;
    const m_12 = -1 * scale * sin;
    const m_21 = scale * sin;
    const m_22 = scale * cos;
// Applying Translation
return [m_11,m_12,0,m_21,m_22,0,x,y,1];
}

function ApplyTransform(trans1, trans2) {
    //trans1
    const a1 = trans1[0];
    const b1 = trans1[1];
    const c1 = trans1[3];
    const d1 = trans1[4];
    const e1 = trans1[6];
    const f1 = trans1[7]; 
    //trans2
    const a2 = trans2[0];
    const b2 = trans2[1];
    const c2 = trans2[3];
    const d2 = trans2[4];
    const e2 = trans2[6];
    const f2 = trans2[7];
    // unifed_trans
    const a_m = a1 * a2 + b1 * c2 + 0;
    const b_m = a1 * b2 + b1 * d2 + 0;
    const c_m = c1 * a2 + d1 * c2 + 0;
    const d_m = c1 * b2 + d1 * d2 + 0;
    const e_m= e1 * a2 + f1 * c2 + 1 * e2;
    const f_m = e1 * b2 + f1 * d2 + 1 * f2;

    // Return the resulting transformation matrix as an array in column-major sequence
    return [a_m, b_m, 0, c_m, d_m, 0, e_m, f_m, 1];
}