/*
 * ============================================================================
 * Copyright © 2014 by Dominic Fox.
 * Copyright for the modifications © 2018-2026 by Thomas Thrien.
 * All Rights Reserved.
 * ============================================================================
 * The MIT License (MIT)
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to
 * deal in the Software without restriction, including without limitation the
 * rights to use, copy, modify, merge, publish, distribute, sublicense, and/or
 * sell copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NON-INFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING
 * FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS
 * IN THE SOFTWARE.
 */

package org.tquadrat.foundation.stream.internal;

import static org.apiguardian.api.API.Status.INTERNAL;
import static org.tquadrat.foundation.lang.Objects.requireNonNullArgument;

import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.Predicate;

import org.apiguardian.api.API;
import org.tquadrat.foundation.annotation.ClassVersion;

/**
 *  <p>{@summary An implementation of
 *  {@link Spliterator}
 *  that takes elements from a stream while the given
 *  {@link Predicate Predicate}
 *  returns {@true}.}</p>
 *
 *  @author Dominic Fox
 *  @modified Thomas Thrien - thomas.thrien@tquadrat.org
 *  @version $Id: TakeWhileSpliterator.java 1339 2026-12-14 15:08:00Z tquadrat $
 *  @since 0.0.7
 *
 *  @param  <T> The type of the stream elements.
 *
 *  @UMLGraph.link
 */
@ClassVersion( sourceVersion = "$Id: TakeWhileSpliterator.java 1339 2026-12-14 15:08:00Z tquadrat $" )
@API( status = INTERNAL, since = "0.0.7" )
public final class TakeWhileSpliterator<T> implements Spliterator<T>
{
        /*------------*\
    ====** Attributes **=======================================================
        \*------------*/
    /**
     *  <p>{@summary The condition for the spliterator.}</p>
     */
    private final Predicate<T> m_Condition;

    /**
     *  <p>{@summary Flag that indicates whether the condition still returns
     *  {@true}.}</p>
     */
    private boolean m_ConditionHolds = true;

    /**
     *  <p>{@summary The source.}</p>
     */
    private final Spliterator<T> m_Source;

        /*--------------*\
    ====** Constructors **=====================================================
        \*--------------*/
    /**
     *  <p>{@summary {@constructor}}</p>>
     *
     *  @param  source  The source.
     *  @param  condition   The condition for the new instance.
     */
    private TakeWhileSpliterator( final Spliterator<T> source, final Predicate<T> condition )
    {
        m_Source = requireNonNullArgument( source, "source" );
        m_Condition = requireNonNullArgument( condition, "condition" );
    }   //  TakeWhileSpliterator()

        /*---------*\
    ====** Methods **==========================================================
        \*---------*/
    /**
     *  {@inheritDoc}
     */
    @Override
    public final int characteristics()
    {
        @SuppressWarnings( "ConstantExpression" )
        final var retValue = m_Source.characteristics() & ~SIZED;

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  characteristics()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final long estimateSize() { return m_ConditionHolds ? m_Source.estimateSize() : 0; }

    /**
     *  <p>{@summary Factory method for instances of {@class}.}</p>
     *
     *  @param  <T> The type of the stream elements.
     *  @param  source  The source.
     *  @param  condition   The condition for the new instance.
     *  @return The new instance.
     */
    public static final <T> TakeWhileSpliterator<T> over( final Spliterator<T> source, final Predicate<T> condition )
    {
        final var retValue = new TakeWhileSpliterator<>( source, condition );

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  over()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final boolean tryAdvance( final Consumer<? super T> action )
    {
        final var retValue = m_ConditionHolds
            && m_Source.tryAdvance( e ->
            {
                //noinspection NestedAssignment,PointlessBooleanExpression
                if( (m_ConditionHolds = m_Condition.test( e )) == true )
                {
                    action.accept( e );
                }
            });

        //---* Done *----------------------------------------------------------
        return retValue;
    }   //  tryAdvance()

    /**
     *  {@inheritDoc}
     */
    @Override
    public final Spliterator<T> trySplit(){ return null; }
}
//  class TakeWhileSpliterator

/*
 *  End of File
 */