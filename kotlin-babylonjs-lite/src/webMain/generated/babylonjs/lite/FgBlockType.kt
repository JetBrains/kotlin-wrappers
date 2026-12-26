// Automatically generated - do not modify!

package babylonjs.lite

import js.reflect.unsafeCast
import js.union.JsUnion

@JsUnion
sealed /* union */
external interface FgBlockType

inline val FgBlockType.Companion.NoOp: FgBlockType
    get() = unsafeCast("NoOp")

inline val FgBlockType.Companion.SceneStart: FgBlockType
    get() = unsafeCast("SceneReadyEvent")

inline val FgBlockType.Companion.SceneTick: FgBlockType
    get() = unsafeCast("SceneTickEvent")

inline val FgBlockType.Companion.OnSelect: FgBlockType
    get() = unsafeCast("OnSelect")

inline val FgBlockType.Companion.SendCustomEvent: FgBlockType
    get() = unsafeCast("SendCustomEvent")

inline val FgBlockType.Companion.ReceiveCustomEvent: FgBlockType
    get() = unsafeCast("ReceiveCustomEvent")

inline val FgBlockType.Companion.StopEventPropagation: FgBlockType
    get() = unsafeCast("StopEventPropagation")

inline val FgBlockType.Companion.Branch: FgBlockType
    get() = unsafeCast("Branch")

inline val FgBlockType.Companion.Sequence: FgBlockType
    get() = unsafeCast("Sequence")

inline val FgBlockType.Companion.Switch: FgBlockType
    get() = unsafeCast("Switch")

inline val FgBlockType.Companion.ForLoop: FgBlockType
    get() = unsafeCast("ForLoop")

inline val FgBlockType.Companion.WhileLoop: FgBlockType
    get() = unsafeCast("WhileLoop")

inline val FgBlockType.Companion.DoN: FgBlockType
    get() = unsafeCast("DoN")

inline val FgBlockType.Companion.MultiGate: FgBlockType
    get() = unsafeCast("MultiGate")

inline val FgBlockType.Companion.WaitAll: FgBlockType
    get() = unsafeCast("WaitAll")

inline val FgBlockType.Companion.Throttle: FgBlockType
    get() = unsafeCast("Throttle")

inline val FgBlockType.Companion.SetDelay: FgBlockType
    get() = unsafeCast("SetDelay")

inline val FgBlockType.Companion.CancelDelay: FgBlockType
    get() = unsafeCast("CancelDelay")

inline val FgBlockType.Companion.Constant: FgBlockType
    get() = unsafeCast("Constant")

inline val FgBlockType.Companion.Add: FgBlockType
    get() = unsafeCast("Add")

inline val FgBlockType.Companion.Subtract: FgBlockType
    get() = unsafeCast("Subtract")

inline val FgBlockType.Companion.Multiply: FgBlockType
    get() = unsafeCast("Multiply")

inline val FgBlockType.Companion.Divide: FgBlockType
    get() = unsafeCast("Divide")

inline val FgBlockType.Companion.Modulo: FgBlockType
    get() = unsafeCast("Modulo")

inline val FgBlockType.Companion.Min: FgBlockType
    get() = unsafeCast("Min")

inline val FgBlockType.Companion.Max: FgBlockType
    get() = unsafeCast("Max")

inline val FgBlockType.Companion.Power: FgBlockType
    get() = unsafeCast("Power")

inline val FgBlockType.Companion.Negation: FgBlockType
    get() = unsafeCast("Negation")

inline val FgBlockType.Companion.Abs: FgBlockType
    get() = unsafeCast("Abs")

inline val FgBlockType.Companion.Sign: FgBlockType
    get() = unsafeCast("Sign")

inline val FgBlockType.Companion.Floor: FgBlockType
    get() = unsafeCast("Floor")

inline val FgBlockType.Companion.Ceil: FgBlockType
    get() = unsafeCast("Ceil")

inline val FgBlockType.Companion.Round: FgBlockType
    get() = unsafeCast("Round")

inline val FgBlockType.Companion.Trunc: FgBlockType
    get() = unsafeCast("Trunc")

inline val FgBlockType.Companion.Fraction: FgBlockType
    get() = unsafeCast("Fraction")

inline val FgBlockType.Companion.Saturate: FgBlockType
    get() = unsafeCast("Saturate")

inline val FgBlockType.Companion.Clamp: FgBlockType
    get() = unsafeCast("Clamp")

inline val FgBlockType.Companion.Exponential: FgBlockType
    get() = unsafeCast("Exponential")

inline val FgBlockType.Companion.Log: FgBlockType
    get() = unsafeCast("Log")

inline val FgBlockType.Companion.Log2: FgBlockType
    get() = unsafeCast("Log2")

inline val FgBlockType.Companion.Log10: FgBlockType
    get() = unsafeCast("Log10")

inline val FgBlockType.Companion.SquareRoot: FgBlockType
    get() = unsafeCast("SquareRoot")

inline val FgBlockType.Companion.CubeRoot: FgBlockType
    get() = unsafeCast("CubeRoot")

inline val FgBlockType.Companion.DegToRad: FgBlockType
    get() = unsafeCast("DegToRad")

inline val FgBlockType.Companion.RadToDeg: FgBlockType
    get() = unsafeCast("RadToDeg")

inline val FgBlockType.Companion.Sin: FgBlockType
    get() = unsafeCast("Sin")

inline val FgBlockType.Companion.Cos: FgBlockType
    get() = unsafeCast("Cos")

inline val FgBlockType.Companion.Tan: FgBlockType
    get() = unsafeCast("Tan")

inline val FgBlockType.Companion.Asin: FgBlockType
    get() = unsafeCast("Asin")

inline val FgBlockType.Companion.Acos: FgBlockType
    get() = unsafeCast("Acos")

inline val FgBlockType.Companion.Atan: FgBlockType
    get() = unsafeCast("Atan")

inline val FgBlockType.Companion.Atan2: FgBlockType
    get() = unsafeCast("Atan2")

inline val FgBlockType.Companion.Sinh: FgBlockType
    get() = unsafeCast("Sinh")

inline val FgBlockType.Companion.Cosh: FgBlockType
    get() = unsafeCast("Cosh")

inline val FgBlockType.Companion.Tanh: FgBlockType
    get() = unsafeCast("Tanh")

inline val FgBlockType.Companion.Asinh: FgBlockType
    get() = unsafeCast("Asinh")

inline val FgBlockType.Companion.Acosh: FgBlockType
    get() = unsafeCast("Acosh")

inline val FgBlockType.Companion.Atanh: FgBlockType
    get() = unsafeCast("Atanh")

inline val FgBlockType.Companion.Equality: FgBlockType
    get() = unsafeCast("Equality")

inline val FgBlockType.Companion.LessThan: FgBlockType
    get() = unsafeCast("LessThan")

inline val FgBlockType.Companion.LessThanOrEqual: FgBlockType
    get() = unsafeCast("LessThanOrEqual")

inline val FgBlockType.Companion.GreaterThan: FgBlockType
    get() = unsafeCast("GreaterThan")

inline val FgBlockType.Companion.GreaterThanOrEqual: FgBlockType
    get() = unsafeCast("GreaterThanOrEqual")

inline val FgBlockType.Companion.IsNaN: FgBlockType
    get() = unsafeCast("IsNaN")

inline val FgBlockType.Companion.IsInfinity: FgBlockType
    get() = unsafeCast("IsInfinity")

inline val FgBlockType.Companion.E: FgBlockType
    get() = unsafeCast("E")

inline val FgBlockType.Companion.PI: FgBlockType
    get() = unsafeCast("PI")

inline val FgBlockType.Companion.Tau: FgBlockType
    get() = unsafeCast("Tau")

inline val FgBlockType.Companion.Inf: FgBlockType
    get() = unsafeCast("Inf")

inline val FgBlockType.Companion.NaN: FgBlockType
    get() = unsafeCast("NaN")

inline val FgBlockType.Companion.Random: FgBlockType
    get() = unsafeCast("Random")

inline val FgBlockType.Companion.Conditional: FgBlockType
    get() = unsafeCast("Conditional")

inline val FgBlockType.Companion.DataSwitch: FgBlockType
    get() = unsafeCast("DataSwitch")

inline val FgBlockType.Companion.BitwiseAnd: FgBlockType
    get() = unsafeCast("BitwiseAnd")

inline val FgBlockType.Companion.BitwiseOr: FgBlockType
    get() = unsafeCast("BitwiseOr")

inline val FgBlockType.Companion.BitwiseXor: FgBlockType
    get() = unsafeCast("BitwiseXor")

inline val FgBlockType.Companion.BitwiseNot: FgBlockType
    get() = unsafeCast("BitwiseNot")

inline val FgBlockType.Companion.BitwiseLeftShift: FgBlockType
    get() = unsafeCast("BitwiseLeftShift")

inline val FgBlockType.Companion.BitwiseRightShift: FgBlockType
    get() = unsafeCast("BitwiseRightShift")

inline val FgBlockType.Companion.LeadingZeros: FgBlockType
    get() = unsafeCast("LeadingZeros")

inline val FgBlockType.Companion.TrailingZeros: FgBlockType
    get() = unsafeCast("TrailingZeros")

inline val FgBlockType.Companion.OneBitsCounter: FgBlockType
    get() = unsafeCast("OneBitsCounter")

inline val FgBlockType.Companion.Length: FgBlockType
    get() = unsafeCast("Length")

inline val FgBlockType.Companion.Normalize: FgBlockType
    get() = unsafeCast("Normalize")

inline val FgBlockType.Companion.Dot: FgBlockType
    get() = unsafeCast("Dot")

inline val FgBlockType.Companion.Cross: FgBlockType
    get() = unsafeCast("Cross")

inline val FgBlockType.Companion.MathInterpolation: FgBlockType
    get() = unsafeCast("MathInterpolation")

inline val FgBlockType.Companion.MathSlerp: FgBlockType
    get() = unsafeCast("MathSlerp")

inline val FgBlockType.Companion.SmoothStep: FgBlockType
    get() = unsafeCast("SmoothStep")

inline val FgBlockType.Companion.RGBToOkLCh: FgBlockType
    get() = unsafeCast("RGBToOkLCh")

inline val FgBlockType.Companion.RGBFromOkLCh: FgBlockType
    get() = unsafeCast("RGBFromOkLCh")

inline val FgBlockType.Companion.VectorSlerp: FgBlockType
    get() = unsafeCast("VectorSlerp")

inline val FgBlockType.Companion.Rotate2D: FgBlockType
    get() = unsafeCast("Rotate2D")

inline val FgBlockType.Companion.Rotate3D: FgBlockType
    get() = unsafeCast("Rotate3D")

inline val FgBlockType.Companion.TransformVector: FgBlockType
    get() = unsafeCast("TransformVector")

inline val FgBlockType.Companion.CombineVector2: FgBlockType
    get() = unsafeCast("CombineVector2")

inline val FgBlockType.Companion.CombineVector3: FgBlockType
    get() = unsafeCast("CombineVector3")

inline val FgBlockType.Companion.CombineVector4: FgBlockType
    get() = unsafeCast("CombineVector4")

inline val FgBlockType.Companion.CombineMatrix2D: FgBlockType
    get() = unsafeCast("CombineMatrix2D")

inline val FgBlockType.Companion.CombineMatrix3D: FgBlockType
    get() = unsafeCast("CombineMatrix3D")

inline val FgBlockType.Companion.CombineMatrix: FgBlockType
    get() = unsafeCast("CombineMatrix")

inline val FgBlockType.Companion.ExtractVector2: FgBlockType
    get() = unsafeCast("ExtractVector2")

inline val FgBlockType.Companion.ExtractVector3: FgBlockType
    get() = unsafeCast("ExtractVector3")

inline val FgBlockType.Companion.ExtractVector4: FgBlockType
    get() = unsafeCast("ExtractVector4")

inline val FgBlockType.Companion.ExtractMatrix2D: FgBlockType
    get() = unsafeCast("ExtractMatrix2D")

inline val FgBlockType.Companion.ExtractMatrix3D: FgBlockType
    get() = unsafeCast("ExtractMatrix3D")

inline val FgBlockType.Companion.ExtractMatrix: FgBlockType
    get() = unsafeCast("ExtractMatrix")

inline val FgBlockType.Companion.Transpose: FgBlockType
    get() = unsafeCast("Transpose")

inline val FgBlockType.Companion.Determinant: FgBlockType
    get() = unsafeCast("Determinant")

inline val FgBlockType.Companion.InvertMatrix: FgBlockType
    get() = unsafeCast("InvertMatrix")

inline val FgBlockType.Companion.MatrixMultiplication: FgBlockType
    get() = unsafeCast("MatrixMultiplication")

inline val FgBlockType.Companion.MatrixCompose: FgBlockType
    get() = unsafeCast("MatrixCompose")

inline val FgBlockType.Companion.MatrixDecompose: FgBlockType
    get() = unsafeCast("MatrixDecompose")

inline val FgBlockType.Companion.Conjugate: FgBlockType
    get() = unsafeCast("Conjugate")

inline val FgBlockType.Companion.AngleBetween: FgBlockType
    get() = unsafeCast("AngleBetween")

inline val FgBlockType.Companion.QuaternionFromAxisAngle: FgBlockType
    get() = unsafeCast("QuaternionFromAxisAngle")

inline val FgBlockType.Companion.AxisAngleFromQuaternion: FgBlockType
    get() = unsafeCast("AxisAngleFromQuaternion")

inline val FgBlockType.Companion.QuaternionFromDirections: FgBlockType
    get() = unsafeCast("QuaternionFromDirections")

inline val FgBlockType.Companion.QuaternionFromUpForward: FgBlockType
    get() = unsafeCast("QuaternionFromUpForward")

inline val FgBlockType.Companion.QuaternionFromAngles: FgBlockType
    get() = unsafeCast("QuaternionFromAngles")

inline val FgBlockType.Companion.QuaternionMultiplication: FgBlockType
    get() = unsafeCast("QuaternionMultiplication")

inline val FgBlockType.Companion.BooleanToFloat: FgBlockType
    get() = unsafeCast("BooleanToFloat")

inline val FgBlockType.Companion.BooleanToInt: FgBlockType
    get() = unsafeCast("BooleanToInt")

inline val FgBlockType.Companion.FloatToBoolean: FgBlockType
    get() = unsafeCast("FloatToBoolean")

inline val FgBlockType.Companion.IntToBoolean: FgBlockType
    get() = unsafeCast("IntToBoolean")

inline val FgBlockType.Companion.IntToFloat: FgBlockType
    get() = unsafeCast("IntToFloat")

inline val FgBlockType.Companion.FloatToInt: FgBlockType
    get() = unsafeCast("FloatToInt")

inline val FgBlockType.Companion.GetProperty: FgBlockType
    get() = unsafeCast("GetProperty")

inline val FgBlockType.Companion.SetProperty: FgBlockType
    get() = unsafeCast("SetProperty")

inline val FgBlockType.Companion.JsonPointerParser: FgBlockType
    get() = unsafeCast("JsonPointerParser")

inline val FgBlockType.Companion.GetVariable: FgBlockType
    get() = unsafeCast("GetVariable")

inline val FgBlockType.Companion.SetVariable: FgBlockType
    get() = unsafeCast("SetVariable")

inline val FgBlockType.Companion.ValueInterpolation: FgBlockType
    get() = unsafeCast("ValueInterpolation")

inline val FgBlockType.Companion.PlayAnimation: FgBlockType
    get() = unsafeCast("PlayAnimation")

inline val FgBlockType.Companion.StopAnimation: FgBlockType
    get() = unsafeCast("StopAnimation")

inline val FgBlockType.Companion.ConsoleLog: FgBlockType
    get() = unsafeCast("ConsoleLog")

