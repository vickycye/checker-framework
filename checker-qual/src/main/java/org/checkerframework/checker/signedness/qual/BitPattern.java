package org.checkerframework.checker.signedness.qual;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.SubtypeOf;

/**
 * The value represents a bit pattern rather than an arithmetic quantity. Values annotated with
 * {@code @BitPattern} should be manipulated using bitwise operations (such as &amp;, |, ^, ~,
 * &lt;&lt;, &gt;&gt;&gt;, &gt;&gt;) rather than arithmetic operations (such as +, -, *, /, %).
 *
 * <p>This annotation is useful for values such as the return value of {@code
 * Double.doubleToLongBits()} or values used as bitsets.
 *
 * <p>{@code @BitPattern} is a subtype of {@code @UnknownSignedness} and a supertype of
 * {@code @SignednessBottom}. It is unrelated to {@code @Signed}, {@code @Unsigned}, and other
 * signedness qualifiers.
 *
 * @checker_framework.manual #signedness-checker Signedness Checker
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@SubtypeOf({UnknownSignedness.class})
public @interface BitPattern {}
