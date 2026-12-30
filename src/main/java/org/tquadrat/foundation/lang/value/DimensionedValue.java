/*
 * ============================================================================
 * Copyright © 2002-2026 by Thomas Thrien.
 * All Rights Reserved.
 * ============================================================================
 * Licensed to the public under the agreements of the GNU Lesser General Public
 * License, version 3.0 (the "License"). You may obtain a copy of the License at
 *
 *      http://www.gnu.org/licenses/lgpl.html
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations
 * under the License.
 */

package org.tquadrat.foundation.lang.value;

import static java.lang.Integer.max;
import static java.lang.String.format;
import static java.math.RoundingMode.HALF_EVEN;
import static java.util.FormattableFlags.LEFT_JUSTIFY;
import static org.apiguardian.api.API.Status.STABLE;
import static org.tquadrat.foundation.lang.Objects.isNull;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;
import static org.tquadrat.foundation.lang.Objects.requireNotBlankArgument;
import static org.tquadrat.foundation.lang.Objects.requireNotEmptyArgument;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Formattable;
import java.util.Formatter;
import java.util.IllegalFormatException;
import java.util.Locale;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;

/**
 *  <p>{@summary The definition for a value with a dimension.}</p>
 *  <p>Usually, instances of classes implementing this interface can be assumed
 *  to be immutable as the <i>value</i> remains always the same. Although
 *  possible, implementors should not add functionality that change that
 *  behaviour. Nevertheless, the results of the methods
 *  {@link #equals(Object)},
 *  {@link #hashCode()},
 *  and
 *  {@link #compareTo(DimensionedValue)}
 *  as well as from
 *  {@link #convert(Dimension)}
 *  remain always stable (while the result from
 *  {@link #value()}
 *  and
 *  {@link #baseValue()}
 *  will remain always the same).</p>
 *  <p>The results from
 *  {@link #toString(Locale,int,int)},
 *  {@link #toString(Locale,int,int,boolean)},
 *  {@link #toString(Locale,String,boolean)}
 *  and
 *  {@link #toString(int,int)},
 *  may differ, depending on the concrete implementation.</p>
 *  <p>All concrete (non-abstract) implementations of this interface should be
 *  {@code final}.</p>
 *
 *  @author Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: DimensionedValue.java 1364 2026-12-28 22:35:35Z tquadrat $
 *  @since 0.15.1
 *
 *  @param  <D> The dimension.
 *
 *  @UMLGraph.link
 */
@SuppressWarnings( "ClassWithTooManyMethods" )
@ClassVersion( sourceVersion = "$Id: DimensionedValue.java 1364 2026-12-28 22:35:35Z tquadrat $" )
@API( status = STABLE, since = "0.25.1" )
public sealed interface DimensionedValue<D extends Dimension> extends Cloneable, Comparable<DimensionedValue<D>>, Formattable, Serializable
    permits ValueBase
{
        /*-----------*\
    ====** Constants **========================================================
        \*-----------*/
    /**
     *  <p>{@summary The rounding mode that is used for the dimensioned
     *  values.}</p>
     */
    public static final RoundingMode ROUNDING_MODE = HALF_EVEN;

    /**
     *  <p>{@summary The scale for the base values: {@value}.}</p>
     */
    public static final int VALUE_SCALE = 30;

        /*------------------------*\
    ====** Static Initialisations **===========================================
        \*------------------------*/
    /**
     *  <p>{@summary The
     *  {@link MathContext}
     *  that is used for the calulations with dimensioned value classes.}</p>
     *  <p>It uses a precision that uses four times the
     *  {@linkplain #VALUE_SCALE scale} number of digits and the
     *  {@link java.math.RoundingMode}
     *  given with
     *  {@link #ROUNDING_MODE}.</p>
     */
    public static final MathContext CALCULATION_MATH_CONTEXT = new MathContext( 4 * VALUE_SCALE, ROUNDING_MODE );

    /**
     *  <p>{@summary The
     *  {@link MathContext}
     *  that is used for rounding dimensioned value classes.}</p>
     *  <p>It uses the
     *  {@link #VALUE_SCALE}
     *  reduced by 1 for the precision and
     *  {@link #ROUNDING_MODE}
     *  as the
     *  {@link java.math.RoundingMode}.</p>
     */
    public static final MathContext ROUNDING_MATH_CONTEXT = new MathContext( VALUE_SCALE - 1, ROUNDING_MODE );

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  <p>{@summary Returns the base unit of the dimension for the value.}</p>
     *
     *  @return The base unit.
     */
    public default D baseUnit()
    {
        @SuppressWarnings( "unchecked" )
        final var retValue = (D) getUnit().baseUnit();

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  baseUnit()

    /**
     *  <p>{@summary Returns the base value (this value, converted to the base
     *  unit).}</p>
     *  <p>According to the result, this is the same as calling</p>
     *  <div class="source-container"><pre>convert( baseUnit() );</pre></div>
     *
     *  @return The numerical value as for the base unit.
     *
     *  @see #convert(Dimension)
     */
    public BigDecimal baseValue();

    /**
     *  <p>{@summary Creates a new copy of this value.}</p>
     *
     *  @return The copy.
     */
    public DimensionedValue<D> clone();

    /**
     *  {@inheritDoc}
     *  <p>The comparison is made based on the
     *  {@link #baseValue()}.</p>
     */
    @Override
    public default int compareTo( final DimensionedValue<D> other )
    {
        final var retValue = Integer.signum( baseValue().compareTo( requireNonNullArgument( other, "other" ).baseValue() ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  compareTo()

    /**
     *  <p>{@summary Converts this value to the given unit and returns the
     *  numerical value.}</p>
     *
     *  @param  unit    The unit.
     *  @return The numerical value of this instance, based on the provided
     *      unit.
     *
     *  @see #baseValue()
     */
    public BigDecimal convert( final D unit );

    /**
     *  <p>{@summary Creates a new copy of this value.}</p>
     *
     *  @return The copy.
     *
     *  @see Object#clone()
     */
    public DimensionedValue<D> copy();

    /**
     *  <p>{@summary Creates a new copy of this value.}</p>
     *
     *  @param  unit    The unit for the new copy.
     *  @return The copy.
     *
     *  @see Object#clone()
     */
    public DimensionedValue<D> copy( final D unit );

    /**
     *  <p>{@summary Divides the value by a dimension-less value and returns
     *  the result without changing this instance.}</p>
     *
     *  @param  divisor The divisor.
     *  @return The new value.
     */
    public default DimensionedValue<D> divide( final BigDecimal divisor )
    {
        final var retValue = newInstance( getUnit(), value().divide( requireNonNullArgument( divisor, "divisor" ), CALCULATION_MATH_CONTEXT ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  divide()

    /**
     *  <p>{@summary Divides the value by a dimension-less value and returns
     *  the result without changing this instance.}</p>
     *
     *  @param  divisor The divisor.
     *  @return The new value.
     */
    public default DimensionedValue<D> divide( final Number divisor )
    {
        final var retValue = divide( BigDecimal.valueOf( requireNonNullArgument( divisor, "divisor" ).doubleValue() ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  divide()

    /**
     *  <p>{@summary Divides the value by a dimension-less value and returns
     *  the result without changing this instance.}</p>
     *
     *  @param  divisor The divisor; it must be possible to parse the given
     *      String into a
     *      {@link BigDecimal}.
     *  @return The new value.
     *  @throws NumberFormatException   The provided value cannot be converted
     *      into a {@code BigDecimal}.
     *
     *  @see BigDecimal#BigDecimal(String)
     */
    public default DimensionedValue<D> divide( final String divisor )
    {
        final var retValue = divide( new BigDecimal( requireNotBlankArgument( divisor, "divisor" ) ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  divide()

    /**
     *  {@inheritDoc}
     *  <p>Two instances of a class implementing this interface are equals if
     *  they are of the <i>same</i> class and if their values, converted to the
     *  base dimension, are equals.</p>
     *
     *  @param  o   The other value.
     *  @return {@true} if they are equal, {@false} if not.
     *
     *  @see Dimension#baseUnit()
     */
    @Override
    public boolean equals( final Object o );

    /**
     *  {@inheritDoc}
     *  <p>The precision is applied to the numerical part only. The width
     *  includes the
     *  {@linkplain Dimension#unitSymbol() unit symbol},
     *  too.</p>
     *
     *  @note In case the {@code formatter} argument is {@null}, this
     *      method throws a {@code NullPointerException} and <i>not</i> the
     *      usual {@code NullArgumentException}, because this method is usually
     *      called by instances of {@code java.util.Formatter}, and those do
     *      not know about our special exceptions.
     *
     *  @throws NullPointerException    The {@code formatter} argument is
     *      {@null}.
     *
     *  @see Formatter
     */
    @SuppressWarnings( "ProhibitedExceptionThrown" )
    @Override
    public default void formatTo( final Formatter formatter, final int flags, final int width, final int precision )
    {
        if( isNull( formatter ) ) throw new NullPointerException( "formatter is null" );

        var s = toString( width, precision );
        final var len = s.length();

        if( ((flags & LEFT_JUSTIFY) == LEFT_JUSTIFY) && (width > len) )
        {
            s = s.concat( " ".repeat( width - len ) );
        }

        /*
         * We do not use Formatter.out().append() because we do not know how to
         * handle the IOException that could be thrown from
         * Appendable.append(). Using Formatter.format() assumes that Formatter
         * knows …
         */
        formatter.format( "%s", s );
    }   //  formatTo()

    /**
     *  <p>{@summary Returns the unit for the value.}</p>
     *
     *  @return The unit.
     */
    public D getUnit();

    /**
     *  <p>{@summary Checks whether the value is 0.}</p>
     *
     *  @return {@true} if the value is 0, {@false} otherwise.
     */
    @API( status = STABLE, since = "0.25.18" )
    public default boolean isZero() { return signum() == 0; }

    /**
     *  {@inheritDoc}
     *  <p>The hash code is based on the
     *  {@linkplain #baseValue() base value}
     *  and
     *  {@linkplain #baseUnit() base unit}
     *  only.</p>
     */
    @Override
    public int hashCode();

    /**
     *  <p>{@summary Multiplies the value by a dimension-less value and returns
     *  the result without changing this instance.}</p>
     *
     *  @param  multiplicand The multiplier.
     *  @return The new value.
     */
    public default DimensionedValue<D> multiply( final BigDecimal multiplicand )
    {
        final var retValue = newInstance( getUnit(), value().multiply( requireNonNullArgument( multiplicand, "multiplicand" ) ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  multiply()

    /**
     *  <p>{@summary Multiplies the value by a dimension-less value and returns
     *  the result without changing this instance.}</p>
     *
     *  @param  multiplicand The multiplier.
     *  @return The new value.
     */
    public default DimensionedValue<D> multiply( final Number multiplicand )
    {
        final var retValue = multiply( BigDecimal.valueOf( requireNonNullArgument( multiplicand, "multiplicand" ).doubleValue() ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  multiply()

    /**
     *  <p>{@summary Multiplies the value by a dimension-less value and returns
     *  the result without changing this instance.}</p>
     *
     *  @param  multiplicand The multiplier; it must be possible to parse the
     *      given String into a
     *      {@link BigDecimal}.
     *  @return The new value.
     *  @throws NumberFormatException   The provided value cannot be converted
     *      into a {@code BigDecimal}.
     *
     *  @see BigDecimal#BigDecimal(String)
     */
    public default DimensionedValue<D> multiply( final String multiplicand )
    {
        final var retValue = multiply( new BigDecimal( requireNotBlankArgument( multiplicand, "multiplicand" ) ) );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  multiply()

    /**
     *  <p>{@summary Creates an instance for the class.}</p>
     *
     *  @param  dimension   The dimension for the new instance.
     *  @param  value   The value for the new instance.
     *  @return The new instance.
     */
    public DimensionedValue<D> newInstance( final D dimension, final BigDecimal value );

    /**
     *  <p>{@summary Creates a new instance for {@class}, based on the given
     *  existing instance.}</p>
     *
     *  @param  other   The other instance.
     *  @param  dimension   The dimension for the new instance.
     *  @return The new instance.
     */
    public DimensionedValue<D> newInstance( final DimensionedValue<D> other, final D dimension );

    /**
     *  <p>{@summary Applies another unit for the value.} This method returns a
     *  new instance of {@class} and does not affect the current instance.</p>
     *
     *  @param  unit    The new unit.
     *  @return A reference to this value.
     */
    public DimensionedValue<D> setUnit( D unit );

    /**
     *  <p>{@summary Returns the result of the {@code signum} function for the
     *  value.}</p>
     *  <p>For dimensions that use non-linear conversions (like temperatures)
     *  it is important to notice that really the
     *  {@linkplain #value() value for the current unit}
     *  is used, and not the
     *  {@linkplain #baseValue() base value}.</p>
     *
     *  @return -1 if the value is negative, 0 if it is 0, and 1 if the
     *      value is positive.
     *
     *  @see BigDecimal#signum()
     */
    @API( status = STABLE, since = "0.25.18" )
    public int signum();

    /**
     *  <p>{@summary Creates a new instance with the sum of this and the given
     *  value, and returns that.}</p>
     *
     *  @param  unit    The unit for the new instance.
     *  @param  summand The value to add.
     *  @return The instance with the sum.
     */
    public DimensionedValue<D> sum( final D unit, final DimensionedValue<D> summand );

    /**
     *  <p>{@summary Creates a new instance with the sum of this and the given
     *  value, and returns that. The unit for the new instance is that of this
     *  instance.}</p>
     *
     *  @param  summand The value to add.
     *  @return The instance with the sum.
     */
    public DimensionedValue<D> sum( final DimensionedValue<D> summand );

    /**
     *  <p>{@summary Returns the String representation for this value};
     *  usually, this is in the format</p>
     *  <pre><code>&lt;<i>numerical value</i>&gt;&nbsp;&lt;<i>unit symbol</i>&gt;</code></pre>
     *  <p>like &quot;{@code 4.5 m}&quot;.</p>
     *  <p>The precision for the mantissa is
     *  provided by the
     *  {@linkplain Dimension#getPrecision() unit}.</p>
     *  <p>If more control over the output format is required, see
     *  {@link #toString(int,int)}.</p>
     */
    @Override
    public String toString();

    /**
     *  <p>{@summary Provides a String representation of this value}, in the
     *  format</p>
     *  <pre><code>&lt;<i>numerical value</i>&gt;&nbsp;&lt;<i>unit symbol</i>&gt;</code></pre>
     *  <p>for the given
     *  {@link Locale}
     *  that determines the decimal separator, like &quot;{@code 4.5 m}&quot;
     *  vs. &quot;{@code 4,5 m}&quot;.</p>
     *  <p>The precision is applied to the numerical part only. The width
     *  includes the
     *  {@linkplain Dimension#unitSymbol() unit symbol}, too.</p>
     *
     *  @param  locale  The locale to use.
     *  @param  width   The minimum number of characters to be written to the
     *      output. If the length of the converted value is less than the width
     *      then the output will be padded by '&nbsp;' until the total number
     *      of characters equals width. The padding is at the beginning, as
     *      numerical values are usually right justified. If {@code width} is
     *      -1 then there is no minimum.
     *  @param  precision   The number of digits for the mantissa of the value.
     *      If {@code precision} is -1 then there is no explicit limit on the
     *      size of the mantissa.
     *  @return The String representation for this value.
     */
    public default String toString( final Locale locale, final int width, final int precision )
    {
        final var retValue = toString( locale, width, precision, false );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toString()

    /**
     *  <p>{@summary Provides a String representation of this value}, in the
     *  format</p>
     *  <pre><code>&lt;<i>numerical value</i>&gt;&nbsp;&lt;<i>unit symbol</i>&gt;</code></pre>
     *  <p>for the given
     *  {@link Locale}
     *  that determines the decimal separator, like &quot;{@code 4.5 m}&quot;
     *  vs. &quot;{@code 4,5 m}&quot;.</p>
     *  <p>The precision is applied to the numerical part only. The width
     *  includes the
     *  {@linkplain Dimension#unitSymbol() unit symbol}, too.</p>
     *
     *  @param  locale  The locale to use.
     *  @param  width   The minimum number of characters to be written to the
     *      output. If the length of the converted value is less than the width
     *      then the output will be padded by '&nbsp;' until the total number
     *      of characters equals width. The padding is at the beginning, as
     *      numerical values are usually right justified. If {@code width} is
     *      -1 then there is no minimum.
     *  @param  precision   The number of digits for the mantissa of the value.
     *      If {@code precision} is -1 then there is no explicit limit on the
     *      size of the mantissa.
     *  @param  useNiceUnit {@true} if the method
     *      {@link Dimension#unitSymbolForPrinting() unitSymbolForPrinting()}
     *      should be used to retrieve the unit symbol, {@false} if the
     *      usual one is sufficient.
     *  @return The String representation for this value.
     */
    public default String toString( final Locale locale, final int width, final int precision, final boolean useNiceUnit )
    {
        final var unitSymbol = useNiceUnit ? getUnit().unitSymbolForPrinting() : getUnit().unitSymbol();
        final var effectiveWidth = width - unitSymbol.length() - 1;

        final var format = new StringBuilder( "%" );
        if( effectiveWidth > 0 ) format.append( effectiveWidth );
        if( precision >= 0 ) format.append( "." ).append( max( 0, precision ) );
        format.append( "f %s" );

        final var retValue = format( requireNonNullArgument( locale, "locale" ), format.toString(), value(), unitSymbol );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toString()

    /**
     *  <p>{@summary Provides a String representation of this value}, in the
     *  format</p>
     *  <pre><code>&lt;<i>numerical value</i>&gt;&nbsp;&lt;<i>unit symbol</i>&gt;</code></pre>
     *  <p>and for the
     *  {@linkplain Locale#getDefault() default Locale},
     *  like &quot;{@code 4.5 m}&quot;, where the Locale determines the decimal
     *  separator.</p>
     *  <p>The precision is applied to the numerical part only. The width
     *  includes the
     *  {@linkplain Dimension#unitSymbol() unit symbol}, too.</p>
     *
     *  @param  width   The minimum number of characters to be written to the
     *      output. If the length of the converted value is less than the width
     *      then the output will be padded by '&nbsp;' until the total number
     *      of characters equals width. The padding is at the beginning, as
     *      numerical values are usually right justified. If {@code width} is
     *      -1 then there is no minimum.
     *  @param  precision   The number of digits for the mantissa of the value.
     *      If {@code precision} is -1 then there is no explicit limit on the
     *      size of the mantissa.
     *  @return The String representation for this value.
     */
    public default String toString( final int width, final int precision )
    {
        final var retValue = toString( Locale.getDefault(), width, precision );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toString()

    /**
     *  <p>{@summary Provides a String representation of this value}, in the
     *  format that is defined by the provided format String.</p>
     *  <p>That format String must contain exactly one '%f' tag and one '%s'
     *  tag; the first takes the numerical value, the second the unit.</p>
     *  <p>The provided
     *  {@link Locale}
     *  determines the decimal separator and the optional thousands'
     *  separator.</p>
     *
     *  @param  locale  The locale to use.
     *  @param  format  The format String.
     *  @param  useNiceUnit {@true} if the method
     *      {@link Dimension#unitSymbolForPrinting() unitSymbolForPrinting()}
     *      should be used to retrieve the unit symbol, {@false} if the
     *      usual one is sufficient.
     *  @return The String representation for this value.
     *  @throws IllegalFormatException  The provided format String is invalid.
     *
     *  @see Formatter
     */
    public default String toString( final Locale locale, final String format, final boolean useNiceUnit ) throws IllegalFormatException
    {
        final var unitSymbol = useNiceUnit ? getUnit().unitSymbolForPrinting() : getUnit().unitSymbol();
        final var retValue = format( requireNonNullArgument( locale, "locale" ), requireNotEmptyArgument( format, "format" ), value(), unitSymbol );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  toString()

    /**
     *  <p>{@summary Returns the numerical value.}</p>
     *
     *  @return The numerical value, based on current dimension.
     */
    public default BigDecimal value() { return convert( getUnit() ); }
}
//  interface DimensionedValue

/*
 *  End of File
 */